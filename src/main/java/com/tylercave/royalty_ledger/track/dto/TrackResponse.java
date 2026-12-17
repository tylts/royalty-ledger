package com.tylercave.royalty_ledger.track.dto;

import com.tylercave.royalty_ledger.track.Track;

import java.time.Instant;

public record TrackResponse(Long id, String title,
                            String artistName,
                            String genre, String isrc,
                            Instant createdAt) {
    public static TrackResponse from(Track entity) {
        return new TrackResponse(entity.getId(), entity.getTitle(), entity.getArtistName(), entity.getGenre(), entity.getIsrc(), entity.getCreatedAt());
    }
}
