package com.riseupcoder.blog.category;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.riseupcoder.blog.category.dto.request.CategoryRequest;
import com.riseupcoder.blog.category.dto.response.CategoryPageResponse;
import com.riseupcoder.blog.category.dto.response.CategoryResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class CategoryController {

	private final CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@GetMapping("/categories")
	public ResponseEntity<CategoryPageResponse> getAllCategories(
			@RequestParam(defaultValue = "0", required = false) int page) {
		CategoryPageResponse categoryPageResponse = categoryService.getAllCategories(page);

		return new ResponseEntity<>(categoryPageResponse, HttpStatus.OK);
	}

	@PostMapping("/categories")
	public ResponseEntity<CategoryResponse> createCategory(@Valid @RequestBody CategoryRequest categoryRequest) {
		CategoryResponse savedCategory = categoryService.createCategory(categoryRequest);
		return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
	}

	@PutMapping("/categories/{categoryId}")
	public ResponseEntity<CategoryResponse> updateCategory(@Valid @RequestBody CategoryRequest categoryRequest,
			@PathVariable UUID categoryId) {
		CategoryResponse updatedCategory = categoryService.updateCategory(categoryId, categoryRequest);
		return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
	}

	@DeleteMapping("/categories/{categoryId}")
	public ResponseEntity<Void> deleteCategory(@PathVariable UUID categoryId) {
		categoryService.deleteCategory(categoryId);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

}
