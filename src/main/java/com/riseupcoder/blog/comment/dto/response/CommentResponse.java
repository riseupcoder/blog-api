package com.riseupcoder.blog.comment.dto.response;

import com.riseupcoder.blog.user.dto.UserSummaryResponse;

import java.time.Instant;
import java.util.UUID;

public record CommentResponse(
        UUID id,
        String content,
        Instant createdAt,
        Instant updatedAt,
        UserSummaryResponse user
) {
}