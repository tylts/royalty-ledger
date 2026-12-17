package com.tylercave.royalty_ledger.track;

import com.tylercave.royalty_ledger.common.ResourceNotFoundException;

public class TrackNotFoundException extends ResourceNotFoundException {
    public TrackNotFoundException(Long id) {
        super("Track " + id + " not found.");
    }
}
