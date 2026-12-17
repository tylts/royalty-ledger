package com.tylercave.royalty_ledger.track;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "track")
public class Track {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @Column(nullable = false, length = 300)
    private String title;

    @Column(nullable = false, length = 200, name = "artist_name")
    private String artistName;

    @Column(length = 50)
    private String genre;

    @Column(unique = true, length = 12)
    private String isrc;

    @Column(name = "created_at", updatable = false, nullable = false)
    private Instant createdAt;

    protected Track() {}

    public Track(String title, String artistName, String genre, String isrc) {
        this.title = title;
        this.artistName = artistName;
        this.genre = genre;
        this.isrc = isrc;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArtistName() {
        return artistName;
    }

    public String getGenre() {
        return genre;
    }

    public String getIsrc() {
        return isrc;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
