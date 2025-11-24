package com.musicrights.dto.song;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SongResponse {
    private Long id;
    private String title;
    private Long artistId;
    private String artistName;
    private Integer releaseYear;
    private Boolean isApproved;
    private List<SongRightResponse> rights;
}
