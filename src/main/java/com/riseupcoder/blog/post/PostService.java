package com.riseupcoder.blog.post;

import com.riseupcoder.blog.post.dto.request.CreatePostRequest;
import com.riseupcoder.blog.post.dto.request.UpdatePostRequest;
import com.riseupcoder.blog.post.dto.response.PostPageResponse;
import com.riseupcoder.blog.post.dto.response.PostResponse;

import java.util.UUID;

public interface PostService {

    PostPageResponse getPosts(UUID categoryId, UUID authorId, String keyword, int page);

    PostResponse getPost(UUID postId);

    PostResponse createPost(CreatePostRequest request, UUID authorId);

    PostResponse updatePost(UUID postId, UpdatePostRequest request, UUID authorId);

    void deletePost(UUID postId, UUID authorId);

}