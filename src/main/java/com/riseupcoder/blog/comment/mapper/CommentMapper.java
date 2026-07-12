package com.riseupcoder.blog.comment.mapper;

import com.riseupcoder.blog.comment.Comment;
import com.riseupcoder.blog.comment.dto.request.CreateCommentRequest;
import com.riseupcoder.blog.comment.dto.request.UpdateCommentRequest;
import com.riseupcoder.blog.comment.dto.response.CommentResponse;
import com.riseupcoder.blog.user.mapper.UserMapper;
import org.mapstruct.Ignored;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface CommentMapper {

    CommentResponse toDto(Comment comment);

    @Ignored(targets = {"id", "post", "user", "createdAt", "updatedAt"})
    Comment toEntity(CreateCommentRequest request);

    @Ignored(targets = {"id", "post", "user", "createdAt", "updatedAt"})
    void updateEntity(UpdateCommentRequest request, @MappingTarget Comment comment);
}
