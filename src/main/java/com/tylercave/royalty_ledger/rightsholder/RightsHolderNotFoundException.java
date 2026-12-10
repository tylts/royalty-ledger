package com.tylercave.royalty_ledger.rightsholder;

import com.tylercave.royalty_ledger.common.ResourceNotFoundException;

public class RightsHolderNotFoundException extends ResourceNotFoundException {
    public RightsHolderNotFoundException(Long id) {
        super("Rights holder " + id + " not found.");
    }
}
