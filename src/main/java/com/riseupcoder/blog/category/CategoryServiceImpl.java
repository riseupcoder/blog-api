package com.riseupcoder.blog.category;

import com.riseupcoder.blog.category.constants.CategoryConstants;
import com.riseupcoder.blog.category.dto.request.CategoryRequest;
import com.riseupcoder.blog.category.dto.response.CategoryPageResponse;
import com.riseupcoder.blog.category.dto.response.CategoryResponse;
import com.riseupcoder.blog.category.mapper.CategoryMapper;
import com.riseupcoder.blog.post.PostRepository;
import com.riseupcoder.blog.shared.exception.APIException;
import com.riseupcoder.blog.shared.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    private final CategoryMapper categoryMapper;

    private final PostRepository postRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository,
                               CategoryMapper categoryMapper,
                               PostRepository postRepository) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
        this.postRepository = postRepository;
    }

    @Override
    public CategoryPageResponse getAllCategories(int page) {

        page = Math.max(page, 0);

        Pageable pageable = PageRequest.of(page, CategoryConstants.PAGE_SIZE);

        Page<Category> categoryPage = categoryRepository.findAll(pageable);

        List<CategoryResponse> categoryResponses =
                categoryPage.getContent().stream().map(categoryMapper::toDto).toList();

        return new CategoryPageResponse(categoryResponses, categoryPage.getNumber(),
                categoryPage.getSize(), categoryPage.getTotalElements(),
                categoryPage.getTotalPages(), categoryPage.isLast());
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest categoryRequest) {
        if (categoryRepository.existsByCategoryName(categoryRequest.categoryName()))
            throw new APIException(
                    "Category with categoryName " + categoryRequest.categoryName() +
                            " already exists.");

        Category category = categoryMapper.toEntity(categoryRequest);

        categoryRepository.save(category);

        return categoryMapper.toDto(category);
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(UUID categoryId, CategoryRequest request) {

        Category category = categoryRepository.findById(categoryId).orElseThrow(
                () -> new ResourceNotFoundException("Category", "categoryId",
                        categoryId));

        category.setName(request.categoryName());

        return categoryMapper.toDto(category);
    }

    @Override
    public void deleteCategory(UUID categoryId) {
        if (!categoryRepository.existsById(categoryId))
            throw new ResourceNotFoundException("Category", "categoryId", categoryId);

        if (postRepository.existsByCategoryId(categoryId))
            throw new APIException("Category is not empty so its not deleted.");

        categoryRepository.deleteById(categoryId);
    }

}
