package com.riseupcoder.blog.post.dto.response;

import java.util.List;

public record PostPageResponse(List<PostResponse> content, int page, int pageSize,
                               long totalElements, int totalPages, boolean isLastPage) {
}