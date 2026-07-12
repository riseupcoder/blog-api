package com.riseupcoder.blog.category;

import java.util.UUID;

import com.riseupcoder.blog.category.dto.request.CategoryRequest;
import com.riseupcoder.blog.category.dto.response.CategoryPageResponse;
import com.riseupcoder.blog.category.dto.response.CategoryResponse;

public interface CategoryService {

	CategoryPageResponse getAllCategories(int page);

	CategoryResponse createCategory(CategoryRequest categoryRequest);

	CategoryResponse updateCategory(UUID categoryId, CategoryRequest categoryRequest);

	void deleteCategory(UUID categoryId);

}
