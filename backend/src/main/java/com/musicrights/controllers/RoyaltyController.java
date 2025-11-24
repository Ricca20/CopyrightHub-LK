package com.musicrights.controllers;

import com.musicrights.dto.royalty.RoyaltyResponse;
import com.musicrights.services.RoyaltyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/royalties")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class RoyaltyController {

    private final RoyaltyService royaltyService;

    @PostMapping("/calculate")
    @PreAuthorize("hasAnyRole('ADMIN', 'LEGAL')")
    public ResponseEntity<List<RoyaltyResponse>> calculateRoyalties(
            @RequestParam Long eventId,
            @RequestParam BigDecimal totalRevenue) {
        List<RoyaltyResponse> royalties = royaltyService.calculateRoyalties(eventId, totalRevenue);
        return ResponseEntity.ok(royalties);
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<RoyaltyResponse>> getRoyaltiesByEvent(@PathVariable Long eventId) {
        List<RoyaltyResponse> royalties = royaltyService.getRoyaltiesByEvent(eventId);
        return ResponseEntity.ok(royalties);
    }

    @GetMapping("/contributor/{contributorId}")
    @PreAuthorize("hasAnyRole('RIGHTS_HOLDER', 'ADMIN')")
    public ResponseEntity<List<RoyaltyResponse>> getRoyaltiesByContributor(@PathVariable Long contributorId) {
        List<RoyaltyResponse> royalties = royaltyService.getRoyaltiesByContributor(contributorId);
        return ResponseEntity.ok(royalties);
    }
}
