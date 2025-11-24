package com.musicrights.services;

import com.musicrights.dto.performance.PerformanceReportRequest;
import com.musicrights.dto.performance.PerformanceReportResponse;
import com.musicrights.entities.Event;
import com.musicrights.entities.EventSong;
import com.musicrights.entities.PerformanceReport;
import com.musicrights.exceptions.ResourceNotFoundException;
import com.musicrights.repositories.EventRepository;
import com.musicrights.repositories.EventSongRepository;
import com.musicrights.repositories.PerformanceReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PerformanceReportService {

    private final PerformanceReportRepository performanceReportRepository;
    private final EventRepository eventRepository;
    private final EventSongRepository eventSongRepository;

    @Transactional
    public PerformanceReportResponse createReport(PerformanceReportRequest request) {
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + request.getEventId()));

        // Get approved songs for the event
        List<EventSong> eventSongs = eventSongRepository.findByEventId(request.getEventId());
        Set<Long> approvedSongIds = eventSongs.stream()
                .map(es -> es.getSong().getId())
                .collect(Collectors.toSet());

        // Check for violations
        StringBuilder violations = new StringBuilder();
        boolean hasViolations = false;

        if (request.getPerformedSongIds() != null) {
            for (Long performedSongId : request.getPerformedSongIds()) {
                if (!approvedSongIds.contains(performedSongId)) {
                    violations.append("Song ID ").append(performedSongId).append(" was not approved for this event. ");
                    hasViolations = true;
                }
            }
        }

        PerformanceReport report = PerformanceReport.builder()
                .event(event)
                .verifiedByAdmin(false)
                .violations(hasViolations ? violations.toString() : "No violations detected")
                .build();

        report = performanceReportRepository.save(report);

        return PerformanceReportResponse.builder()
                .id(report.getId())
                .eventId(event.getId())
                .eventName(event.getName())
                .verifiedByAdmin(report.getVerifiedByAdmin())
                .violations(report.getViolations())
                .hasViolations(hasViolations)
                .build();
    }

    public PerformanceReportResponse getReportByEventId(Long eventId) {
        PerformanceReport report = performanceReportRepository.findByEventId(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Performance report not found for event: " + eventId));

        return mapToResponse(report);
    }

    @Transactional
    public PerformanceReportResponse verifyReport(Long reportId) {
        PerformanceReport report = performanceReportRepository.findById(reportId)
                .orElseThrow(() -> new ResourceNotFoundException("Performance report not found with id: " + reportId));

        report.setVerifiedByAdmin(true);
        report = performanceReportRepository.save(report);

        return mapToResponse(report);
    }

    private PerformanceReportResponse mapToResponse(PerformanceReport report) {
        return PerformanceReportResponse.builder()
                .id(report.getId())
                .eventId(report.getEvent().getId())
                .eventName(report.getEvent().getName())
                .verifiedByAdmin(report.getVerifiedByAdmin())
                .violations(report.getViolations())
                .hasViolations(!report.getViolations().equals("No violations detected"))
                .build();
    }
}
