package com.musicrights.controllers;

import com.musicrights.dto.performance.PerformanceReportRequest;
import com.musicrights.dto.performance.PerformanceReportResponse;
import com.musicrights.services.PerformanceReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/performance-reports")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class PerformanceReportController {

    private final PerformanceReportService performanceReportService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ORGANIZER', 'ADMIN')")
    public ResponseEntity<PerformanceReportResponse> createReport(@Valid @RequestBody PerformanceReportRequest request) {
        PerformanceReportResponse response = performanceReportService.createReport(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<PerformanceReportResponse> getReportByEventId(@PathVariable Long eventId) {
        PerformanceReportResponse report = performanceReportService.getReportByEventId(eventId);
        return ResponseEntity.ok(report);
    }

    @PutMapping("/{reportId}/verify")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PerformanceReportResponse> verifyReport(@PathVariable Long reportId) {
        PerformanceReportResponse response = performanceReportService.verifyReport(reportId);
        return ResponseEntity.ok(response);
    }
}
