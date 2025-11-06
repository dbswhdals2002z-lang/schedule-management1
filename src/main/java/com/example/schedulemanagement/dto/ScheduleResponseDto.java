package com.example.schedulemanagement.dto;

import com.example.schedulemanagement.entity.Schedule;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class ScheduleResponseDto {
    //속성
    private Long id;
    private String title;
    private String contents;
    private String author;
  //  private String password; (요구사항: 응답 시 비밀번호는 제외)
  private LocalDateTime createdAt;
  private LocalDateTime modifiedAt;
    //생성자
    public ScheduleResponseDto(Schedule schedule){
        this.id = schedule.getId();
        this.title = schedule.getTitle();
        this.contents = schedule.getContents();
        this.author = schedule.getAuthor();
        this.createdAt= schedule.getCreatedAt();
        this.modifiedAt = schedule.getModifiedAt();



    }
    //기능
}
