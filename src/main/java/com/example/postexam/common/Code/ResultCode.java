package com.example.postexam.common.Code;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode {
    CREATE_POST_SUCCESS("C001","포스트생성성공"),

    READ_POSTS_SUCCESS("R001","포스트 목록 불러오기 성공"),
    READ_POST_DETAIL_SUCCESS("R002","포스트 디테일 불러오기 성공"),
    SEARCH_POST_SUCCESS("R003","포스트 검색 성공"),

    UPDATE_POST_SUCCESS("U001","포스트 업데이트 성공"),

    DELETE_POST_SUCCESS("D001","포스트 삭제 성공"),
    
    
    POST_NOT_FOUND("E001","포스트 찾기 실패")
    ;


    private final String code;
    private final String message;


}
