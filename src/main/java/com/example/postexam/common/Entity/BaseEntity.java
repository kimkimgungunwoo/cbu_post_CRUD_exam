package com.example.postexam.common.Entity;


import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter

//createdAt , updatedAt 필드가 baseEntity 테이블 생성되지 않고 자동 주입
@MappedSuperclass

// Auditing 기능을 적용 시키는 어노테이션 각 엔티티에 직접 createdAt, updatedAt을 설정할 필요가 없게 만듦
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {


    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    //수정하면 자동으로 됨
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
