package com.musicrights.dto.song;

import com.musicrights.enums.ContributionType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SongRightRequest {
    
    @NotNull(message = "Song ID is required")
    private Long songId;
    
    @NotBlank(message = "Contributor name is required")
    private String contributorName;
    
    @NotNull(message = "Contribution type is required")
    private ContributionType contributionType;
    
    @NotNull(message = "Percentage is required")
    @Min(value = 0, message = "Percentage must be at least 0")
    @Max(value = 100, message = "Percentage cannot exceed 100")
    private Double percentage;
}
