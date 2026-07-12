package com.riseupcoder.blog.post;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface PostRepository extends JpaRepository<Post, UUID>,
        JpaSpecificationExecutor<Post> {

    @Query(value = "SELECT EXISTS(SELECT 1 FROM posts where category_id = :categoryId )", nativeQuery = true)
    boolean existsByCategoryId(UUID categoryId);

}
