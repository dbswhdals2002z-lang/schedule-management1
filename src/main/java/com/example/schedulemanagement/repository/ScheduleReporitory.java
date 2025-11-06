package com.example.schedulemanagement.repository;

import com.example.schedulemanagement.entity.Schedule;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface ScheduleReporitory extends JpaRepository<Schedule, Long> {
    // 전체조회 즉, 다건조회 (수정일 기준 내림차순)
   List<Schedule> findAllByOrderByModifiedAtDesc = List.of();

   // 작성자명 수정 후 내림차순 정렬
    List<Schedule> findAllByAuthorOrderByModifiedAtDesc(String author);


}
