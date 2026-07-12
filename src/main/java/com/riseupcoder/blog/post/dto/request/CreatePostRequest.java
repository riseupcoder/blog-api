package com.riseupcoder.blog.post.dto.request;

import com.riseupcoder.blog.post.enums.PostStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;
import java.util.UUID;

public record CreatePostRequest(

        @NotBlank
        String title,

        @NotBlank
        String content,

        @NotNull
        PostStatus status,

        @NotNull
        UUID categoryId,

        @NotEmpty
        Set<@NotBlank String> tags

) {
}