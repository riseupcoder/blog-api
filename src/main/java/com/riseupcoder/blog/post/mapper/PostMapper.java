package com.riseupcoder.blog.post.mapper;

import com.riseupcoder.blog.post.Post;
import com.riseupcoder.blog.post.dto.request.CreatePostRequest;
import com.riseupcoder.blog.post.dto.request.UpdatePostRequest;
import com.riseupcoder.blog.post.dto.response.PostResponse;
import com.riseupcoder.blog.tag.Tag;
import org.mapstruct.Ignored;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface PostMapper {

    @Mapping(target = "category", source = "category.name")
    @Mapping(target = "author", source = "author.name")
    @Mapping(target = "tags", source = "tags")
    PostResponse toDto(Post post);

    default Set<String> mapTags(Set<Tag> tags) {

        if (tags == null) {
            return Set.of();
        }

        return tags.stream().map(Tag::getName).collect(Collectors.toSet());
    }

    @Ignored(targets = {"id", "author", "category", "tags", "comments", "readingTime",
            "createdAt", "updatedAt"})
    Post toEntity(CreatePostRequest request);

    @Ignored(targets = {"id", "author", "category", "tags", "comments", "readingTime",
            "createdAt", "updatedAt"})
    void updateEntity(UpdatePostRequest request, @MappingTarget Post post);
}