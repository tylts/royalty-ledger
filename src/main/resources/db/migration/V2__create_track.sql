CREATE TABLE track
(
    id  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    title VARCHAR(300) NOT NULL,
    artist_name VARCHAR(200) NOT NULL,
    genre VARCHAR(50),
    isrc VARCHAR(12),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT uq_track_isrc_length CHECK ( isrc IS NULL OR char_length(isrc) = 12 )
);