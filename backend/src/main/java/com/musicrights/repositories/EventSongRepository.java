package com.musicrights.repositories;

import com.musicrights.entities.EventSong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventSongRepository extends JpaRepository<EventSong, Long> {
    List<EventSong> findByEventId(Long eventId);
    List<EventSong> findBySongId(Long songId);
}
