package com.example.postexam.domain.Post.Dto;


import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class PostInfo {
    private Long id;
    private Long userId;
    private String title;
    private LocalDateTime createdAt;

    @Builder
    public PostInfo(Long id, Long userId, String title, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.createdAt = createdAt;
    }

}
