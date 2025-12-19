package dev.eduardo.minischedule.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import dev.eduardo.minischedule.model.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END FROM Schedule s "
         + "WHERE s.user = :user "
         + "AND s.id <> :excludeId "
         + "AND ("
         + "   (s.fromDate BETWEEN :fromDate AND :toDate) OR "
         + "   (s.toDate BETWEEN :fromDate AND :toDate) OR "
         + "   (s.fromDate <= :fromDate AND s.toDate >= :toDate)"
         + ")")
    boolean existsConflictingSchedule(@Param("user") String user, 
                                    @Param("fromDate") LocalDateTime fromDate, 
                                    @Param("toDate") LocalDateTime toDate, 
                                    @Param("excludeId") Long excludeId);
}
