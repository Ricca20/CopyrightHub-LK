package com.musicrights.services;

import com.musicrights.dto.royalty.RoyaltyResponse;
import com.musicrights.entities.*;
import com.musicrights.exceptions.ResourceNotFoundException;
import com.musicrights.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoyaltyService {

    private final RoyaltyRepository royaltyRepository;
    private final EventRepository eventRepository;
    private final EventSongRepository eventSongRepository;
    private final SongRightRepository songRightRepository;

    @Transactional
    public List<RoyaltyResponse> calculateRoyalties(Long eventId, BigDecimal totalRevenue) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));

        List<EventSong> eventSongs = eventSongRepository.findByEventId(eventId);
        List<Royalty> royalties = new ArrayList<>();

        BigDecimal revenuePerSong = totalRevenue.divide(BigDecimal.valueOf(eventSongs.size()), 2, BigDecimal.ROUND_HALF_UP);

        for (EventSong eventSong : eventSongs) {
            Song song = eventSong.getSong();
            List<SongRight> rights = songRightRepository.findBySongId(song.getId());

            for (SongRight right : rights) {
                BigDecimal royaltyAmount = revenuePerSong
                        .multiply(BigDecimal.valueOf(right.getPercentage()))
                        .divide(BigDecimal.valueOf(100), 2, BigDecimal.ROUND_HALF_UP);

                Royalty royalty = Royalty.builder()
                        .event(event)
                        .song(song)
                        .contributorName(right.getContributorName())
                        .amount(royaltyAmount)
                        .percentage(right.getPercentage())
                        .build();

                royalties.add(royaltyRepository.save(royalty));
            }
        }

        return royalties.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<RoyaltyResponse> getRoyaltiesByEvent(Long eventId) {
        return royaltyRepository.findByEventId(eventId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<RoyaltyResponse> getRoyaltiesByContributor(Long contributorId) {
        return royaltyRepository.findByContributorId(contributorId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private RoyaltyResponse mapToResponse(Royalty royalty) {
        return RoyaltyResponse.builder()
                .id(royalty.getId())
                .eventId(royalty.getEvent().getId())
                .eventName(royalty.getEvent().getName())
                .songId(royalty.getSong().getId())
                .songTitle(royalty.getSong().getTitle())
                .contributorName(royalty.getContributorName())
                .amount(royalty.getAmount())
                .percentage(royalty.getPercentage())
                .build();
    }
}
