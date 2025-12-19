package dev.eduardo.minischedule.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import dev.eduardo.minischedule.dto.ScheduleCreateRequest;
import dev.eduardo.minischedule.dto.ScheduleResponse;
import dev.eduardo.minischedule.dto.ScheduleUpdateRequest;
import dev.eduardo.minischedule.mapper.ScheduleMapper;
import dev.eduardo.minischedule.model.Schedule;
import dev.eduardo.minischedule.repository.ScheduleRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    
    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Transactional
    public ScheduleResponse create(@Valid ScheduleCreateRequest request) {

        validateIntervalRequest(request.fromDate(), request.toDate());
        validateConflicts(request.user(), request.fromDate(), request.toDate(), null);
        Schedule schedule = ScheduleMapper.toEntity(request);
        scheduleRepository.save(schedule);
        return ScheduleMapper.toResponse(schedule);
    }

    @Transactional
    public ScheduleResponse updateSchedule(Long id, @Valid ScheduleUpdateRequest request) {
        Schedule schedule = scheduleRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Schedule not found with id: " + id));

        ScheduleMapper.merge(schedule, request);
        validateIntervalRequest(schedule.getFromDate(), schedule.getToDate());
        validateConflicts(schedule.getUser(), schedule.getFromDate(), schedule.getToDate(), schedule.getId());
        scheduleRepository.save(schedule);
        return ScheduleMapper.toResponse(schedule);
    }

    @Transactional
    public ScheduleResponse cancelSchedule(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Schedule not found with id: " + id));

        schedule.setStatus(dev.eduardo.minischedule.model.StatusSchedule.CANCELLED);
        schedule.setUpdatedAt(LocalDateTime.now());
        scheduleRepository.save(schedule);
        return ScheduleMapper.toResponse(schedule);
    }

    @Transactional
    public ScheduleResponse completeSchedule(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Schedule not found with id: " + id));

        schedule.setStatus(dev.eduardo.minischedule.model.StatusSchedule.COMPLETED);
        schedule.setUpdatedAt(LocalDateTime.now());
        scheduleRepository.save(schedule);
        return ScheduleMapper.toResponse(schedule);
    }

    public ScheduleResponse getScheduleById(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Schedule not found with id: " + id));

        return ScheduleMapper.toResponse(schedule);
    }
    
    private void validateIntervalRequest(LocalDateTime fromDate, LocalDateTime toDate) {
        if (fromDate == null || toDate == null) {
            throw new IllegalArgumentException("From date and to date must not be null.");
        }

        if (fromDate.isAfter(toDate)) {
            throw new IllegalArgumentException("From date must be before to date.");
        }
    }

    private void validateConflicts(String user, LocalDateTime fromDate, LocalDateTime toDate, Long excludeId) {
        boolean hasConflict = scheduleRepository.existsConflictingSchedule(
            user,
            fromDate,
            toDate,
            excludeId
        );

        if (hasConflict) {
            throw new IllegalArgumentException("There is a scheduling conflict for the given user and time interval.");
        }
    }
}
