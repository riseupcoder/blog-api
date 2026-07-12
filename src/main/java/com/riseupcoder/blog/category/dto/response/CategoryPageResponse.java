package com.riseupcoder.blog.category.dto.response;

import java.util.List;

import lombok.Builder;

@Builder
public record CategoryPageResponse(List<CategoryResponse> content, Integer page, Integer pageSize, Long totalElements,
		Integer totalPages, Boolean isLastPage) {

}
