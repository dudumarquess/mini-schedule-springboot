package dev.eduardo.minischedule.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ScheduleUpdateRequest(
    @NotBlank @Size(max = 120) String title,
    @Size(max = 4000) String description,
    LocalDateTime fromDate,
    LocalDateTime toDate
) {}