package com.musicrights.repositories;

import com.musicrights.entities.SongRight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRightRepository extends JpaRepository<SongRight, Long> {
    List<SongRight> findBySongId(Long songId);
}
