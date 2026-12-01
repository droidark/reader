package com.livrerian.reader.client.myanimelist.response;

import com.livrerian.reader.model.client.myanimelist.response.MangaDetailsResponse;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class MangaDetailsResponseTest {

    private final JsonMapper mapper = JsonMapper.builder().build();

    @Test
    void shouldDeserializeMangaDetailsResponse() throws Exception {
        try (InputStream input = getClass().getResourceAsStream(
                "/fixtures/myanimelist/manga-details-response.json")) {

            assertNotNull(input);

            MangaDetailsResponse response =
                    mapper.readValue(input, MangaDetailsResponse.class);

            assertNotNull(response);
            assertEquals(119161L, response.id());
            assertEquals("Spy x Family", response.title());

            assertEquals(4, response.genres().size());
            assertEquals(1, response.authors().size());

            MangaDetailsResponse.Genre demographic =
                    response.genres().get(3);

            assertEquals(27L, demographic.id());
            assertEquals("Shounen", demographic.name());

            MangaDetailsResponse.AuthorEntry author =
                    response.authors().getFirst();

            assertEquals("Story & Art", author.role());
            assertEquals(3543L, author.node().id());
            assertEquals("Tatsuya", author.node().firstName());
            assertEquals("Endou", author.node().lastName());
        }
    }
}