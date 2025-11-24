package com.musicrights.repositories;

import com.musicrights.entities.PerformanceReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PerformanceReportRepository extends JpaRepository<PerformanceReport, Long> {
    Optional<PerformanceReport> findByEventId(Long eventId);
    List<PerformanceReport> findByVerifiedByAdmin(Boolean verifiedByAdmin);
}
