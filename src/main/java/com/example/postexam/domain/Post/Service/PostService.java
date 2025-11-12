package com.example.postexam.domain.Post.Service;

import com.example.postexam.domain.Post.Dto.*;
import com.example.postexam.domain.Post.Entity.Post;
import com.example.postexam.domain.Post.Repository.PostRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    @Transactional
    public CreatePostResponse createPost(CreatePostRequest createPostRequest) {
        Post post=postRepository.save(Post.builder().title(createPostRequest.getTitle()).content(createPostRequest.getContent()).userId(createPostRequest.getUserId()).build());
        return CreatePostResponse.builder().id(post.getId()).
                title(post.getTitle()).
                content(post.getContent()).
                createdAt(post.getCreatedAt()).
                userId(post.getUserId())
                .build();
    }

    public List<PostInfo> readPosts(){
        return postRepository.getAllPostInfo();
    }

    public PostDetail getPostDetailById(Long id){
        Post post=postRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Post not found"));
        return PostDetail.builder().
                id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .createdAt(post.getCreatedAt())
                .userId(post.getUserId())
                .updatedAt(post.getUpdatedAt())
                .build();
    }
    @Transactional
    public void updatePost(Long id,UpdatePostRequest updatePostRequest){
        Post post=postRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Post not found"));

        post.setTitle(updatePostRequest.getTitle());
        post.setContent(updatePostRequest.getContent());

    }
    @Transactional
    public void deletePost(Long id){
        Post post=postRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Post not found"));
        postRepository.delete(post);
    }

    public List<PostInfo> searchPosts(String keyword){
        List<Post> posts = postRepository.findByTitleContaining(keyword);

        return posts.stream().map(post -> PostInfo.builder().
                id(post.getId()).
                userId(post.getUserId()).
                title(post.getTitle()).
                createdAt(post.getCreatedAt()).
                build()).
        toList();
    }



}
