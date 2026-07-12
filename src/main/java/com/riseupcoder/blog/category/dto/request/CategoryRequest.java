package com.riseupcoder.blog.category.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CategoryRequest(@NotBlank(message = "category name is required.") @Size(min = 3, max = 30,
		message = "CategoryName must contain atleast 3 characters.") @Pattern(regexp = "^[\\w\\s-]+$",
				message = "Category name can only contain letters, numbers, spaces and hyphens.") String categoryName) {
}
