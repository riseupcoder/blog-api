package com.riseupcoder.blog.category.mapper;

import org.mapstruct.Ignored;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.riseupcoder.blog.category.Category;
import com.riseupcoder.blog.category.dto.request.CategoryRequest;
import com.riseupcoder.blog.category.dto.response.CategoryResponse;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

	@Ignored(targets = { "id" })
	@Mapping(target = "name", source = "categoryName")
	Category toEntity(CategoryRequest categoryRequest);

	@Mapping(target = "categoryName", source = "name")
	CategoryResponse toDto(Category category);

}
