package com.riseupcoder.blog.tag;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;
import java.util.UUID;

public interface TagRepository extends JpaRepository<Tag, UUID> {

    Set<Tag> findAllByNameIn(Set<String> requestedTags);
}
