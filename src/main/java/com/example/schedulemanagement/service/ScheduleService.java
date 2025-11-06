package com.example.schedulemanagement.service;

import com.example.schedulemanagement.dto.*;
import com.example.schedulemanagement.entity.Schedule;
import com.example.schedulemanagement.repository.ScheduleReporitory;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor // 생성자 주입 완료(의존성 주입)

public class ScheduleService {
    //속성
    private final ScheduleReporitory scheduleReporitory;

    //생성자


    //기능
    @Transactional
    //"crateSchedule"이라는 메서드 이름 선언
    public ScheduleResponseDto createSchedule(ScheduleRequsestDto requestDto) {
        Schedule schedule = new Schedule(requestDto);
        Schedule savedSchedule = scheduleReporitory.save(schedule);
        return new ScheduleResponseDto(savedSchedule);

    }//단건 조회

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public GetScheduleResponse findOne(Long scheduleId) {
        Schedule schedule = scheduleReporitory.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("없는 스케쥴입니다")
        );
        return new GetScheduleResponse(
                schedule.getId(),
                schedule.getContents(),
                schedule.getTitle(),
                schedule.getAuthor(),
                schedule.getCreatedAt(),
                schedule.getCreatedAt());
    }//다건 조회(전체 조회)

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<GetScheduleResponse> findAll() {
        List<Schedule> schedules = scheduleReporitory.findAll();
        List<GetScheduleResponse> dtos = new ArrayList<>();
        //향상된 for문 완성 schedule.for
        for (Schedule schedule : schedules) {
            dtos.add(
                    new GetScheduleResponse(
                            schedule.getId(),
                            schedule.getContents(),
                            schedule.getTitle(),
                            schedule.getAuthor(),
                            schedule.getCreatedAt(),
                            schedule.getCreatedAt()
                    )

            );

        }
        return dtos;
    }

    @Transactional
    public UpdateScheduleResponse updateSchedule(Long scheduleId, UpdateScheduleRequest request) {
        Schedule schedule = scheduleReporitory.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("없는 스케쥴입니다")
        );
        schedule.updatePassword(request.getPassword());
        return new UpdateScheduleResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContents(),
                schedule.getAuthor(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()


        );

    }
    @Transactional
    public void delete(Long scheduleId) {
        boolean existence= scheduleReporitory.existsById(scheduleId);

        if (!existence) {
            throw new IllegalStateException("없는 스케쥴입니다");
        }
        scheduleReporitory.deleteById(scheduleId);
    }
}
