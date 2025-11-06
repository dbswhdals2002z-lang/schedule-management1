package com.example.schedulemanagement.entity;

import com.example.schedulemanagement.dto.ScheduleRequsestDto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "schedules")
@NoArgsConstructor(access= AccessLevel.PROTECTED)

public class Schedule {

    //속성
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title; // 일정 제목

    @Column(nullable = false)
    private String contents; // 일정 내용

    @Column(nullable = false)
    private String author; // 작성자명

    @Column(nullable = false)
    private String password; // 비밀번호

    @Column(nullable = false)
    private LocalDateTime createdAt; // 작성일 //`작성/수정일`은 날짜와 시간을 모두 포함한 형태 :LocalDateTime

    @Column(nullable = false)
    private LocalDateTime modifiedAt;  // 수정일

    //생성자 (ID를 제외한 나머지)
    public Schedule(String title,String contents,String author,String password,LocalDateTime createdAt,LocalDateTime modifiedAt){
    this.contents = contents;
        this.title = title;
        this.author = author;
        this.password = password;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }

    public Schedule(ScheduleRequsestDto requestDto) {
    }

    public void updatePassword(String password) {

    }
    //기능
}
