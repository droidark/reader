package com.livrerian.reader.model.client.myanimelist.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * Represents the raw response returned by the MyAnimeList
 * manga search endpoint.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record MangaSearchResponse(
        List<Entry> data
) {

    /**
     * Wraps an individual manga search result.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Entry(
            Node node
    ) {}

    /**
     * Represents a manga identified by its MyAnimeList ID and title.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Node(
            long id,
            String title
    ) {}
}
