package com.musicrights.dto.song;

import com.musicrights.enums.ContributionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SongRightResponse {
    private Long id;
    private Long songId;
    private String contributorName;
    private ContributionType contributionType;
    private Double percentage;
}
