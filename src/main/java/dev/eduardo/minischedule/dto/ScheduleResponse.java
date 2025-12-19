package dev.eduardo.minischedule.dto;

import java.time.LocalDateTime;

import dev.eduardo.minischedule.model.StatusSchedule;

public record ScheduleResponse(
    Long id,
    String title,
    String description,
    LocalDateTime fromDate,
    LocalDateTime toDate,
    StatusSchedule status,
    String user,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}