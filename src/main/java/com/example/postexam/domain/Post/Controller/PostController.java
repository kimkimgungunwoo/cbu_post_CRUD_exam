package com.example.postexam.domain.Post.Controller;


import com.example.postexam.common.Code.ResultCode;
import com.example.postexam.common.Dto.ResultResponse;
import com.example.postexam.domain.Post.Dto.CreatePostRequest;
import com.example.postexam.domain.Post.Dto.PostDetail;
import com.example.postexam.domain.Post.Dto.PostInfo;
import com.example.postexam.domain.Post.Dto.UpdatePostRequest;
import com.example.postexam.domain.Post.Service.PostService;
import jakarta.persistence.EntityNotFoundException;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/post")
public class PostController {
    private final PostService postService;

    @PostMapping
    public ResponseEntity<ResultResponse> createPost
            (@RequestBody CreatePostRequest createPostRequest) {
        return ResponseEntity.ok(ResultResponse.of(ResultCode.CREATE_POST_SUCCESS,
                postService.createPost(createPostRequest)));

    }

    @GetMapping
    public ResponseEntity<ResultResponse> getPosts() {

        List<PostInfo> posts=postService.readPosts();
        return ResponseEntity.ok(ResultResponse.of(ResultCode.READ_POSTS_SUCCESS,
        posts));

    }

    @GetMapping("/{id}")
    public ResponseEntity<ResultResponse> getPost(@PathVariable Long id) {
        try {
            PostDetail post=postService.getPostDetailById(id);
            return ResponseEntity.ok(ResultResponse.of(ResultCode.READ_POST_DETAIL_SUCCESS,
                    post));
        }
        catch (EntityNotFoundException e){
            return ResponseEntity.badRequest().body(ResultResponse.of(ResultCode.POST_NOT_FOUND,null));
        }
    }

    @GetMapping("/search")
    public ResponseEntity<ResultResponse> searchPost(@RequestParam String keyword) {
        return ResponseEntity.ok(ResultResponse.of(ResultCode.SEARCH_POST_SUCCESS,postService.searchPosts(keyword)));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<ResultResponse> updatePost(@PathVariable Long id, @RequestBody UpdatePostRequest updatePostRequest) {
        try {
            postService.updatePost(id, updatePostRequest);
            return ResponseEntity.ok(ResultResponse.of(ResultCode.UPDATE_POST_SUCCESS,null));
        }
        catch (EntityNotFoundException e){
            return ResponseEntity.badRequest().body(ResultResponse.of(ResultCode.POST_NOT_FOUND,null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResultResponse> deletePost(@PathVariable Long id) {
        try {
            postService.deletePost(id);
            return ResponseEntity.ok(ResultResponse.of(ResultCode.DELETE_POST_SUCCESS,null));
        }
        catch (EntityNotFoundException e){
            return ResponseEntity.badRequest().body(ResultResponse.of(ResultCode.POST_NOT_FOUND,null));
        }
    }




}
