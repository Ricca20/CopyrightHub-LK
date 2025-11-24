package com.musicrights.repositories;

import com.musicrights.entities.Royalty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoyaltyRepository extends JpaRepository<Royalty, Long> {
    List<Royalty> findByEventId(Long eventId);
    List<Royalty> findByContributorId(Long contributorId);
    List<Royalty> findBySongId(Long songId);
}
