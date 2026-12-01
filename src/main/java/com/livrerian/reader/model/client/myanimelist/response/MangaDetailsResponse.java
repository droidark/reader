package com.livrerian.reader.model.client.myanimelist.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Represents the raw response returned by the MyAnimeList
 * manga details endpoint.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record MangaDetailsResponse(
        long id,
        String title,
        List<Genre> genres,
        List<AuthorEntry> authors
) {

    /**
     * Represents a genre or demographic classification
     * provided by MyAnimeList.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Genre(
            long id,
            String name
    ) {}

    /**
     * Represents an author and their contribution to a work.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record AuthorEntry(
            AuthorNode node,
            String role
    ) {}

    /**
     * Represents an author registered in MyAnimeList.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record AuthorNode(
            long id,
            @JsonProperty("first_name") String firstName,
            @JsonProperty("last_name") String lastName
    ) {}
}
