package com.tylercave.royalty_ledger.track;

import com.tylercave.royalty_ledger.track.dto.CreateTrackRequest;
import com.tylercave.royalty_ledger.track.dto.TrackResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tracks")
public class TrackController {
    private final TrackService trackService;


    public TrackController(TrackService trackService) {
        this.trackService = trackService;

    }

    @PostMapping
    public ResponseEntity<TrackResponse> createTrack(@Valid @RequestBody CreateTrackRequest request) {
        TrackResponse response = trackService.create(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{id}")
    public TrackResponse getById(@PathVariable Long id) {
        return trackService.getById(id);
    }

    @GetMapping()
    public List<TrackResponse> getAll() {
        return trackService.findAll();
    }

}
