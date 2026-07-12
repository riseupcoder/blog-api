package com.riseupcoder.blog.comment;

import com.riseupcoder.blog.comment.dto.request.CreateCommentRequest;
import com.riseupcoder.blog.comment.dto.request.UpdateCommentRequest;
import com.riseupcoder.blog.comment.dto.response.CommentResponse;
import com.riseupcoder.blog.comment.dto.response.CommentSliceResponse;
import com.riseupcoder.blog.shared.security.BlogUserDetails;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<CommentSliceResponse> getComments(@PathVariable UUID postId,
                                                            @RequestParam(defaultValue = "0") int page) {

        return ResponseEntity.ok(commentService.getComments(page, postId));
    }

    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<CommentResponse> createComment(@PathVariable UUID postId,
                                                         @Valid @RequestBody CreateCommentRequest request,
                                                         @AuthenticationPrincipal BlogUserDetails userDetails) {

        CommentResponse response = commentService.createComment(postId, request,
                userDetails.getUser().getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/comments/{commentId}")
    public ResponseEntity<CommentResponse> updateComment(@PathVariable UUID commentId,
                                                         @Valid @RequestBody UpdateCommentRequest request,
                                                         @AuthenticationPrincipal BlogUserDetails userDetails) {

        CommentResponse updatedComment = commentService.updateComment(commentId, request,
                userDetails.getUser().getId());

        return ResponseEntity.ok(updatedComment);
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable UUID commentId,
                                              @AuthenticationPrincipal BlogUserDetails userDetails) {

        commentService.deleteComment(commentId, userDetails.getUser().getId());

        return ResponseEntity.noContent().build();
    }
}