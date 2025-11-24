package com.musicrights.services;

import com.musicrights.dto.song.SongRequest;
import com.musicrights.dto.song.SongResponse;
import com.musicrights.dto.song.SongRightRequest;
import com.musicrights.dto.song.SongRightResponse;
import com.musicrights.entities.Artist;
import com.musicrights.entities.Song;
import com.musicrights.entities.SongRight;
import com.musicrights.exceptions.ResourceNotFoundException;
import com.musicrights.repositories.ArtistRepository;
import com.musicrights.repositories.SongRepository;
import com.musicrights.repositories.SongRightRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SongService {

    private final SongRepository songRepository;
    private final ArtistRepository artistRepository;
    private final SongRightRepository songRightRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public SongResponse createSong(SongRequest request) {
        Artist artist = artistRepository.findById(request.getArtistId())
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id: " + request.getArtistId()));

        Song song = Song.builder()
                .title(request.getTitle())
                .artist(artist)
                .releaseYear(request.getReleaseYear())
                .isApproved(false)
                .build();

        song = songRepository.save(song);
        return mapToResponse(song);
    }

    public List<SongResponse> getAllSongs() {
        return songRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<SongResponse> getApprovedSongs() {
        return songRepository.findByIsApproved(true).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public SongResponse getSongById(Long id) {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Song not found with id: " + id));
        return mapToResponse(song);
    }

    public List<SongResponse> getSongsByArtist(Long artistId) {
        return songRepository.findByArtistId(artistId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public SongResponse approveSong(Long id) {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Song not found with id: " + id));
        song.setIsApproved(true);
        song = songRepository.save(song);
        return mapToResponse(song);
    }

    @Transactional
    public SongRightResponse addSongRight(SongRightRequest request) {
        Song song = songRepository.findById(request.getSongId())
                .orElseThrow(() -> new ResourceNotFoundException("Song not found with id: " + request.getSongId()));

        SongRight songRight = SongRight.builder()
                .song(song)
                .contributorName(request.getContributorName())
                .contributionType(request.getContributionType())
                .percentage(request.getPercentage())
                .build();

        songRight = songRightRepository.save(songRight);
        return modelMapper.map(songRight, SongRightResponse.class);
    }

    public List<SongRightResponse> getSongRights(Long songId) {
        return songRightRepository.findBySongId(songId).stream()
                .map(right -> modelMapper.map(right, SongRightResponse.class))
                .collect(Collectors.toList());
    }

    private SongResponse mapToResponse(Song song) {
        List<SongRightResponse> rights = songRightRepository.findBySongId(song.getId()).stream()
                .map(right -> modelMapper.map(right, SongRightResponse.class))
                .collect(Collectors.toList());

        return SongResponse.builder()
                .id(song.getId())
                .title(song.getTitle())
                .artistId(song.getArtist().getId())
                .artistName(song.getArtist().getStageName())
                .releaseYear(song.getReleaseYear())
                .isApproved(song.getIsApproved())
                .rights(rights)
                .build();
    }
}
