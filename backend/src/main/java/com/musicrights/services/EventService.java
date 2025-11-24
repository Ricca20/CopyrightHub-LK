package com.musicrights.services;

import com.musicrights.dto.event.EventRequest;
import com.musicrights.dto.event.EventResponse;
import com.musicrights.entities.Event;
import com.musicrights.entities.EventSong;
import com.musicrights.entities.Song;
import com.musicrights.entities.User;
import com.musicrights.exceptions.ResourceNotFoundException;
import com.musicrights.repositories.EventRepository;
import com.musicrights.repositories.EventSongRepository;
import com.musicrights.repositories.SongRepository;
import com.musicrights.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final EventSongRepository eventSongRepository;
    private final UserRepository userRepository;
    private final SongRepository songRepository;

    @Transactional
    public EventResponse createEvent(EventRequest request) {
        User organizer = userRepository.findById(request.getOrganizerId())
                .orElseThrow(() -> new ResourceNotFoundException("Organizer not found with id: " + request.getOrganizerId()));

        Event event = Event.builder()
                .organizer(organizer)
                .name(request.getName())
                .location(request.getLocation())
                .date(request.getDate())
                .isApproved(false)
                .build();

        event = eventRepository.save(event);

        // Add songs to event
        if (request.getSongIds() != null && !request.getSongIds().isEmpty()) {
            for (Long songId : request.getSongIds()) {
                Song song = songRepository.findById(songId)
                        .orElseThrow(() -> new ResourceNotFoundException("Song not found with id: " + songId));
                
                EventSong eventSong = EventSong.builder()
                        .event(event)
                        .song(song)
                        .build();
                eventSongRepository.save(eventSong);
            }
        }

        return mapToResponse(event);
    }

    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public EventResponse getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
        return mapToResponse(event);
    }

    public List<EventResponse> getEventsByOrganizer(Long organizerId) {
        return eventRepository.findByOrganizerId(organizerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public EventResponse approveEvent(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
        event.setIsApproved(true);
        event = eventRepository.save(event);
        return mapToResponse(event);
    }

    private EventResponse mapToResponse(Event event) {
        List<String> songTitles = eventSongRepository.findByEventId(event.getId()).stream()
                .map(es -> es.getSong().getTitle())
                .collect(Collectors.toList());

        return EventResponse.builder()
                .id(event.getId())
                .organizerId(event.getOrganizer().getId())
                .organizerName(event.getOrganizer().getName())
                .name(event.getName())
                .location(event.getLocation())
                .date(event.getDate())
                .isApproved(event.getIsApproved())
                .songTitles(songTitles)
                .build();
    }
}
