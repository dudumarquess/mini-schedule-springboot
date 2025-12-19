package dev.eduardo.minischedule.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.eduardo.minischedule.dto.ScheduleCreateRequest;
import dev.eduardo.minischedule.dto.ScheduleResponse;
import dev.eduardo.minischedule.dto.ScheduleUpdateRequest;
import dev.eduardo.minischedule.service.ScheduleService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public ScheduleResponse createSchedule(@Valid @RequestBody ScheduleCreateRequest request) {
        return scheduleService.create(request);
    }

    @PutMapping("/{id}")
    public ScheduleResponse updateSchedule(@PathVariable Long id, @Valid @RequestBody ScheduleUpdateRequest request) {
        return scheduleService.updateSchedule(id, request);
    }

    @PutMapping("/{id}/cancel")
    public ScheduleResponse cancelSchedule(@PathVariable Long id) {
        return scheduleService.cancelSchedule(id);
    }

    @PutMapping("/{id}/complete")
    public ScheduleResponse completeSchedule(@PathVariable Long id) {
        return scheduleService.completeSchedule(id);
    }

    @GetMapping("/{id}")
    public ScheduleResponse getScheduleById(@PathVariable Long id) {
        return scheduleService.getScheduleById(id);
    }

}
