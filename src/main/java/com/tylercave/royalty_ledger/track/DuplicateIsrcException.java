package com.tylercave.royalty_ledger.track;

import com.tylercave.royalty_ledger.common.ConflictException;

public class DuplicateIsrcException extends ConflictException {
    public DuplicateIsrcException(String isrc) {
        super("A track with ISRC " + isrc +" already exists.");
    }
}
