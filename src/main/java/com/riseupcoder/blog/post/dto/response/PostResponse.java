package com.riseupcoder.blog.post.dto.response;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public record PostResponse(UUID id, String title, String content, String author,
                           Instant createdAt, Instant updatedAt, String category,
                           Set<String> tags) {
}