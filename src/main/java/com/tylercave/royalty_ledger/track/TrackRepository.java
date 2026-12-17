package com.tylercave.royalty_ledger.track;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TrackRepository extends JpaRepository<Track, Long> {
    boolean existsByIsrc(String isrc);
}
