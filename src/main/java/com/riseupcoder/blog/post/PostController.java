package com.riseupcoder.blog.post;

import com.riseupcoder.blog.post.dto.request.CreatePostRequest;
import com.riseupcoder.blog.post.dto.request.UpdatePostRequest;
import com.riseupcoder.blog.post.dto.response.PostPageResponse;
import com.riseupcoder.blog.post.dto.response.PostResponse;
import com.riseupcoder.blog.shared.security.BlogUserDetails;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public ResponseEntity<PostPageResponse> getPosts(
            @RequestParam(required = false) UUID categoryId,
            @RequestParam(required = false) UUID authorId,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page) {

        PostPageResponse response =
                postService.getPosts(categoryId, authorId, keyword, page);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostResponse> getPost(@PathVariable UUID postId) {

        PostResponse response = postService.getPost(postId);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @Valid @RequestBody CreatePostRequest request,
            @AuthenticationPrincipal BlogUserDetails userDetails) {

        PostResponse response =
                postService.createPost(request, userDetails.getUser().getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{postId}")
    public ResponseEntity<PostResponse> updatePost(@PathVariable UUID postId,
                                                   @Valid @RequestBody UpdatePostRequest request,
                                                   @AuthenticationPrincipal BlogUserDetails userDetails) {

        PostResponse response =
                postService.updatePost(postId, request, userDetails.getUser().getId());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> deletePost(@PathVariable UUID postId,
                                           @AuthenticationPrincipal BlogUserDetails userDetails) {

        postService.deletePost(postId, userDetails.getUser().getId());

        return ResponseEntity.noContent().build();
    }
}

