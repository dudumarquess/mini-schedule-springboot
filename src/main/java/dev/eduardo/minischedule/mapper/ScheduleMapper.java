package dev.eduardo.minischedule.mapper;

import java.time.LocalDateTime;

import dev.eduardo.minischedule.dto.ScheduleCreateRequest;
import dev.eduardo.minischedule.dto.ScheduleResponse;
import dev.eduardo.minischedule.dto.ScheduleUpdateRequest;
import dev.eduardo.minischedule.model.Schedule;
import dev.eduardo.minischedule.model.StatusSchedule;

public class ScheduleMapper {
    
    public static Schedule toEntity(ScheduleCreateRequest request) {
        return Schedule.builder()
            .title(request.title())
            .description(request.description())
            .fromDate(request.fromDate())
            .toDate(request.toDate())
            .user(request.user())
            .status(StatusSchedule.SCHEDULED)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();
    }

    public static void merge(Schedule schedule, ScheduleUpdateRequest request) {
        if (request.title() != null) {
            schedule.setTitle(request.title());
        }

        if (request.description() != null) {
            schedule.setDescription(request.description());
        }
        
        if (request.fromDate() != null) {
            schedule.setFromDate(request.fromDate());
        }

        if (request.toDate() != null) {
            schedule.setToDate(request.toDate());
        }
        schedule.setUpdatedAt(LocalDateTime.now());
    }

    public static ScheduleResponse toResponse(Schedule schedule) {
        return new ScheduleResponse(
            schedule.getId(),
            schedule.getTitle(),
            schedule.getDescription(),
            schedule.getFromDate(),
            schedule.getToDate(),
            schedule.getStatus(),
            schedule.getUser(),
            schedule.getCreatedAt(),
            schedule.getUpdatedAt()
        );
    }
}
