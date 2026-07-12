package com.riseupcoder.blog.comment;

import com.riseupcoder.blog.comment.constants.CommentConstants;
import com.riseupcoder.blog.comment.dto.request.CreateCommentRequest;
import com.riseupcoder.blog.comment.dto.request.UpdateCommentRequest;
import com.riseupcoder.blog.comment.dto.response.CommentResponse;
import com.riseupcoder.blog.comment.dto.response.CommentSliceResponse;
import com.riseupcoder.blog.comment.mapper.CommentMapper;
import com.riseupcoder.blog.post.Post;
import com.riseupcoder.blog.post.PostRepository;
import com.riseupcoder.blog.shared.exception.APIException;
import com.riseupcoder.blog.shared.exception.ResourceNotFoundException;
import com.riseupcoder.blog.user.User;
import com.riseupcoder.blog.user.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    public CommentServiceImpl(CommentRepository commentRepository,
                              PostRepository postRepository,
                              UserRepository userRepository,
                              CommentMapper commentMapper) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.commentMapper = commentMapper;
    }


    @Override
    @Transactional(readOnly = true)
    public CommentSliceResponse getComments(int page, UUID postId) {

        page = Math.max(page, 0);

        Pageable pageable = PageRequest.of(page, CommentConstants.COMMENT_PAGE_SIZE,
                Sort.by(CommentConstants.COMMENT_ORDER_BY).descending());

        Slice<Comment> commentSlice = commentRepository.findByPostId(postId, pageable);

        List<CommentResponse> comments =
                commentSlice.getContent().stream().map(commentMapper::toDto).toList();

        return new CommentSliceResponse(comments, commentSlice.getNumber(),
                commentSlice.getSize(), commentSlice.hasNext());
    }

    @Override
    @Transactional
    public CommentResponse createComment(UUID postId, CreateCommentRequest request,
                                         UUID userId) {

        Comment comment = commentMapper.toEntity(request);

        comment.setPost(getPost(postId));
        comment.setUser(getUser(userId));

        Comment savedComment = commentRepository.save(comment);

        return commentMapper.toDto(savedComment);
    }

    @Override
    @Transactional
    public CommentResponse updateComment(UUID commentId, UpdateCommentRequest request,
                                         UUID userId) {

        Comment comment = getComment(commentId);

        validateCommentOwner(comment, userId);

        commentMapper.updateEntity(request, comment);

        Comment updatedComment = commentRepository.save(comment);

        return commentMapper.toDto(updatedComment);
    }

    @Override
    @Transactional
    public void deleteComment(UUID commentId, UUID userId) {

        Comment comment = getComment(commentId);

        validateCommentOwner(comment, userId);

        commentRepository.delete(comment);
    }

    // --------------------------------- Util ------------------------------------

    private Comment getComment(UUID commentId) {

        return commentRepository.findById(commentId).orElseThrow(
                () -> new ResourceNotFoundException("Comment", "commentId", commentId));
    }

    private Post getPost(UUID postId) {

        return postRepository.findById(postId).orElseThrow(
                () -> new ResourceNotFoundException("Post", "postId", postId));
    }

    private User getUser(UUID userId) {

        return userRepository.findById(userId)
                .orElseThrow(() -> new APIException("User not found"));
    }

    private void validateCommentOwner(Comment comment, UUID userId) {

        if (!comment.getUser().getId().equals(userId)) {
            throw new APIException("You are not allowed to modify this comment.");
        }
    }
}
