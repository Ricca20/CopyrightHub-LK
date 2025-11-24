package com.musicrights.dto.performance;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceReportResponse {
    private Long id;
    private Long eventId;
    private String eventName;
    private Boolean verifiedByAdmin;
    private String violations;
    private Boolean hasViolations;
}
