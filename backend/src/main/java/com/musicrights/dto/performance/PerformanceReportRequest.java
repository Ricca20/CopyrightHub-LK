package com.musicrights.dto.performance;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceReportRequest {
    
    @NotNull(message = "Event ID is required")
    private Long eventId;
    
    private List<Long> performedSongIds;
    
    private String notes;
}
