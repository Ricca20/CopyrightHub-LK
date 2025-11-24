package com.musicrights.dto.song;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SongRequest {
    
    @NotBlank(message = "Title is required")
    private String title;
    
    @NotNull(message = "Artist ID is required")
    private Long artistId;
    
    private Integer releaseYear;
}
