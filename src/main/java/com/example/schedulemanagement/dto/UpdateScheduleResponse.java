package com.example.schedulemanagement.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter

public class UpdateScheduleResponse {
    private  Long id;
    private  String  title;
    private  String  contents;
    private String  author;
    //private final String password; (요구사항: 응답 시 비밀번호는 제외)
    private  LocalDateTime createdAt;
    private  LocalDateTime modifiedAt;

    public UpdateScheduleResponse(String title, Long id, String contents, String author , LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.id = id;
        this.title = title;
        this.contents = contents;
        this.author = author;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }

    public UpdateScheduleResponse(Long id, String title, String contents, String author, LocalDateTime createdAt, LocalDateTime createdAt1) {
    }
}

