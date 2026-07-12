package com.riseupcoder.blog.post;

import com.riseupcoder.blog.post.enums.PostStatus;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public final class PostSpecification {

    private PostSpecification() {
    }

    public static Specification<Post> hasCategory(UUID categoryId) {

        if (categoryId == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) ->
                cb.equal(root.get("category").get("id"), categoryId);
    }

    public static Specification<Post> hasAuthor(UUID authorId) {

        if (authorId == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) ->
                cb.equal(root.get("author").get("id"), authorId);
    }

    public static Specification<Post> hasKeyword(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return Specification.unrestricted();
        }

        String pattern = "%" + keyword.toLowerCase() + "%";

        return (root, query, cb) ->
                cb.or(cb.like(cb.lower(root.get("title")), pattern));
    }

    public static Specification<Post> isPublished() {

        return (root, query, cb) ->
                cb.equal(root.get("status"), PostStatus.PUBLISHED);
    }
}