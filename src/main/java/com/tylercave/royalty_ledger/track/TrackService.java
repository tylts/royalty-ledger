package com.tylercave.royalty_ledger.track;

import com.tylercave.royalty_ledger.track.dto.CreateTrackRequest;
import com.tylercave.royalty_ledger.track.dto.TrackResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TrackService {
    private final TrackRepository trackRepository;

    public TrackService(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    @Transactional
    public TrackResponse create(CreateTrackRequest request) {
        if (request.isrc() != null && trackRepository.existsByIsrc(request.isrc())) {
            throw new DuplicateIsrcException(request.isrc());
        }
        Track track = new Track(request.title(), request.artistName(), request.genre(), request.isrc());
        Track saved = trackRepository.save(track);
        return TrackResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public TrackResponse getById(Long id) {
        return trackRepository.findById(id).map(TrackResponse::from)
                .orElseThrow(() -> new TrackNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<TrackResponse> findAll() {
        return trackRepository.findAll()
                .stream()
                .map(TrackResponse::from)
                .toList();
    }


}
