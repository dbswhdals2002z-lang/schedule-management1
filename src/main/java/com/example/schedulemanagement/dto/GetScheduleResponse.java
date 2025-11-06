package com.example.schedulemanagement.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter

public class GetScheduleResponse {
    //속성
    private final Long id;
    private  final String title;
    private  final String contents;
    private  final String author;
    private  final String password;
    private  final LocalDateTime createdAt;
    private  final LocalDateTime modifiedAt;
    //생성자
    public GetScheduleResponse(Long id, String title, String contents, String author, LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.id = id;
        this.title = title;
        this.contents = contents;
        this.author = author;
        this.password = password;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }
}
