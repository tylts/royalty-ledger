package com.tylercave.royalty_ledger.track.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateTrackRequest(@NotBlank @Size(max = 300) String title,
                                 @NotBlank @Size(max = 200) String artistName,
                                 @Size(max = 50) String genre,
                                 @Pattern(regexp = "^[A-Z]{2}[A-Z0-9]{3}\\d{7}$", message = "must be a valid 12-character ISRC") String isrc) {


}
