package com.musicrights.dto.royalty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoyaltyResponse {
    private Long id;
    private Long eventId;
    private String eventName;
    private Long songId;
    private String songTitle;
    private Long contributorId;
    private String contributorName;
    private BigDecimal amount;
    private Double percentage;
}
