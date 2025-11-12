package com.example.postexam.domain.Post.Dto;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class PostDetail {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private Long userId;
    private LocalDateTime updatedAt;


    @Builder
    public PostDetail(Long id, String title, String content, LocalDateTime createdAt, Long userId, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
        this.userId = userId;
        this.updatedAt = updatedAt;

    }

}
