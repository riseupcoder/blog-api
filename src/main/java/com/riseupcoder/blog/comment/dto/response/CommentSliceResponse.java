package com.riseupcoder.blog.comment.dto.response;

import java.util.List;

public record CommentSliceResponse(
        List<CommentResponse> content,
        int page,
        int size,
        boolean hasNext
) {
}