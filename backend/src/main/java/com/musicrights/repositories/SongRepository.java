package com.musicrights.repositories;

import com.musicrights.entities.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {
    List<Song> findByArtistId(Long artistId);
    List<Song> findByIsApproved(Boolean isApproved);
    List<Song> findByArtistIdAndIsApproved(Long artistId, Boolean isApproved);
}
