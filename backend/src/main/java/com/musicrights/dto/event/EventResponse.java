package com.musicrights.dto.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventResponse {
    private Long id;
    private Long organizerId;
    private String organizerName;
    private String name;
    private String location;
    private LocalDate date;
    private Boolean isApproved;
    private List<String> songTitles;
}
