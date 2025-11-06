package com.example.schedulemanagement.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
//request인데 오타나서 requseest라고함 일단 진행
public class ScheduleRequsestDto {
    //속성
    private String title;
    private String contents;
    private String author;
    private String password; //(요구사항: 요청 시에는 비밀번호 포함 ,응답 시 비밀번호는 제외)



    //생성자

    //기능
}
