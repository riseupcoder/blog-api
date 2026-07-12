package com.riseupcoder.blog.post;

import com.riseupcoder.blog.category.Category;
import com.riseupcoder.blog.category.CategoryRepository;
import com.riseupcoder.blog.post.dto.request.CreatePostRequest;
import com.riseupcoder.blog.post.dto.request.UpdatePostRequest;
import com.riseupcoder.blog.post.dto.response.PostPageResponse;
import com.riseupcoder.blog.post.dto.response.PostResponse;
import com.riseupcoder.blog.post.mapper.PostMapper;
import com.riseupcoder.blog.shared.exception.APIException;
import com.riseupcoder.blog.shared.exception.ResourceNotFoundException;
import com.riseupcoder.blog.tag.Tag;
import com.riseupcoder.blog.tag.TagRepository;
import com.riseupcoder.blog.user.User;
import com.riseupcoder.blog.user.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final UserRepository userRepository;
    private final PostMapper postMapper;

    public PostServiceImpl(PostRepository postRepository,
                           CategoryRepository categoryRepository,
                           TagRepository tagRepository, UserRepository userRepository,
                           PostMapper postMapper) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
        this.userRepository = userRepository;
        this.postMapper = postMapper;
    }


    @Override
    public PostPageResponse getPosts(UUID categoryId, UUID authorId, String keyword,
                                     int page) {

        page = Math.max(page, 0);

        Pageable pageable = PageRequest.of(page, 10);

        Specification<Post> specification = PostSpecification.hasAuthor(authorId)
                .and(PostSpecification.hasCategory(categoryId))
                .and(PostSpecification.hasKeyword(keyword))
                .and(PostSpecification.isPublished());

        Page<Post> postPage = postRepository.findAll(specification, pageable);

        List<PostResponse> posts =
                postPage.getContent().stream().map(postMapper::toDto).toList();

        return new PostPageResponse(posts, postPage.getNumber(), postPage.getSize(),
                postPage.getTotalElements(), postPage.getTotalPages(), postPage.isLast());
    }

    @Override
    public PostResponse getPost(UUID postId) {

        Post post = postRepository.findById(postId).orElseThrow(
                () -> new ResourceNotFoundException("Post", "postId", postId));

        return postMapper.toDto(post);
    }

    @Override
    @Transactional
    public PostResponse createPost(CreatePostRequest request, UUID authorId) {

        Post post = postMapper.toEntity(request);

        post.setCategory(getCategory(request.categoryId()));
        post.getTags().addAll(resolveTags(request.tags()));
        post.setAuthor(getAuthor(authorId));
        post.setReadingTime(calculateReadingTime(request.content()));

        Post savedPost = postRepository.save(post);

        return postMapper.toDto(savedPost);
    }

    @Override
    @Transactional
    public PostResponse updatePost(UUID postId, UpdatePostRequest request,
                                   UUID authorId) {

        Post post = postRepository.findById(postId).orElseThrow(
                () -> new ResourceNotFoundException("Post", "postId", postId));

        // Authorization
        if (!post.getAuthor().getId().equals(authorId)) {
            throw new APIException("You are not allowed to update this post.");
        }

        // Simple fields (title, content, status)
        postMapper.updateEntity(request, post);

        // Category
        post.setCategory(getCategory(request.categoryId()));

        // Tags
        post.getTags().clear();
        post.getTags().addAll(resolveTags(request.tags()));

        // Reading time
        post.setReadingTime(calculateReadingTime(request.content()));

        Post updatedPost = postRepository.save(post);

        return postMapper.toDto(updatedPost);
    }

    @Override
    @Transactional
    public void deletePost(UUID postId, UUID authorId) {

        Post post = postRepository.findById(postId).orElseThrow(
                () -> new ResourceNotFoundException("Post", "postId", postId));

        if (!post.getAuthor().getId().equals(authorId)) {
            throw new APIException("You are not allowed to delete this post.");
        }

        postRepository.delete(post);
    }

    // ------------------------------- Util -----------------------------------------

    private Set<Tag> resolveTags(Set<String> requestedTags) {

        if (requestedTags == null || requestedTags.isEmpty()) return Set.of();

        Set<Tag> existingTags = tagRepository.findAllByNameIn(requestedTags);

        Set<String> missingTags = new HashSet<>(requestedTags);

        for (Tag tag : existingTags) {
            missingTags.remove(tag.getName());
        }

        Set<Tag> newTags = missingTags.stream().map(name -> {
            Tag tag = new Tag();
            tag.setName(name.trim().toLowerCase());
            return tag;
        }).collect(Collectors.toSet());

        if (!newTags.isEmpty()) {
            tagRepository.saveAll(newTags);
            existingTags.addAll(newTags);
        }

        return existingTags;
    }

    private Category getCategory(UUID categoryId) {

        return categoryRepository.findById(categoryId).orElseThrow(
                () -> new ResourceNotFoundException("Category", "categoryId",
                        categoryId));
    }

    private User getAuthor(UUID authorId) {

        return userRepository.findById(authorId)
                .orElseThrow(() -> new APIException("Author not found"));
    }

    private int calculateReadingTime(String content) {

        if (content == null || content.isBlank()) {
            return 0;
        }

        int words = content.trim().split("\\s+").length;

        return Math.max(1, (int) Math.ceil(words / 200.0));
    }
}
