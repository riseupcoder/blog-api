package com.riseupcoder.blog.post.dto.request;

import com.riseupcoder.blog.post.enums.PostStatus;

import java.util.Set;
import java.util.UUID;

public record UpdatePostRequest(String title, String content, PostStatus status,
                                UUID categoryId, Set<String> tags) {
}