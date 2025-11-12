package com.example.postexam.domain.Post.Dto;


import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
public class CreatePostRequest {
    private String title;
    private String content;
    private Long userId;
    private int category;



}
