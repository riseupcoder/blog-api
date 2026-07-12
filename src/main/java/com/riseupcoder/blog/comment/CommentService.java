package com.riseupcoder.blog.comment;

import com.riseupcoder.blog.comment.dto.request.CreateCommentRequest;
import com.riseupcoder.blog.comment.dto.request.UpdateCommentRequest;
import com.riseupcoder.blog.comment.dto.response.CommentResponse;
import com.riseupcoder.blog.comment.dto.response.CommentSliceResponse;

import java.util.UUID;

public interface CommentService {

    CommentSliceResponse getComments(int page, UUID postId);

    CommentResponse createComment(UUID postId, CreateCommentRequest request, UUID userId);

    CommentResponse updateComment(UUID commentId, UpdateCommentRequest request,
                                  UUID userId);

    void deleteComment(UUID commentId, UUID userId);
}
