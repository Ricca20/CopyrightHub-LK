package com.musicrights.controllers;

import com.musicrights.dto.song.SongRequest;
import com.musicrights.dto.song.SongResponse;
import com.musicrights.dto.song.SongRightRequest;
import com.musicrights.dto.song.SongRightResponse;
import com.musicrights.services.SongService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/songs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class SongController {

    private final SongService songService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ARTIST', 'ADMIN')")
    public ResponseEntity<SongResponse> createSong(@Valid @RequestBody SongRequest request) {
        SongResponse response = songService.createSong(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<SongResponse>> getAllSongs() {
        List<SongResponse> songs = songService.getAllSongs();
        return ResponseEntity.ok(songs);
    }

    @GetMapping("/approved")
    public ResponseEntity<List<SongResponse>> getApprovedSongs() {
        List<SongResponse> songs = songService.getApprovedSongs();
        return ResponseEntity.ok(songs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SongResponse> getSongById(@PathVariable Long id) {
        SongResponse song = songService.getSongById(id);
        return ResponseEntity.ok(song);
    }

    @GetMapping("/artist/{artistId}")
    public ResponseEntity<List<SongResponse>> getSongsByArtist(@PathVariable Long artistId) {
        List<SongResponse> songs = songService.getSongsByArtist(artistId);
        return ResponseEntity.ok(songs);
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SongResponse> approveSong(@PathVariable Long id) {
        SongResponse response = songService.approveSong(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/rights")
    @PreAuthorize("hasAnyRole('ARTIST', 'RIGHTS_HOLDER', 'ADMIN')")
    public ResponseEntity<SongRightResponse> addSongRight(@Valid @RequestBody SongRightRequest request) {
        SongRightResponse response = songService.addSongRight(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{songId}/rights")
    public ResponseEntity<List<SongRightResponse>> getSongRights(@PathVariable Long songId) {
        List<SongRightResponse> rights = songService.getSongRights(songId);
        return ResponseEntity.ok(rights);
    }
}
