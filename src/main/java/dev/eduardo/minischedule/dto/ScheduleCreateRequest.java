package dev.eduardo.minischedule.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record ScheduleCreateRequest(
    @NotBlank @Size(max = 120) String title,

    @Size(max = 4000) String description,
    @NotNull LocalDateTime fromDate,
    @NotNull LocalDateTime toDate,
    @NotBlank @Size(max = 80) String user
) {}
