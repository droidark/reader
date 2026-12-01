package com.livrerian.reader.client.myanimelist.response;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class MangaSearchResponseTest {

    private final JsonMapper mapper = JsonMapper.builder().build();

    @Test
    void shouldDeserializeMangaSearchResponse() throws Exception {
        try (InputStream input = getClass().getResourceAsStream(
                "/fixtures/myanimelist/manga-search-response.json")) {

            assertNotNull(input);

            MangaSearchResponse response =
                    mapper.readValue(input, MangaSearchResponse.class);

            assertNotNull(response);
            assertEquals(4, response.data().size());

            MangaSearchResponse.Node node =
                    response.data().getFirst().node();

            assertEquals(119161L, node.id());
            assertEquals("Spy x Family", node.title());
        }
    }

    @Test
    void shouldDeserializeEmptySearchResponse() {
        String json = """
            {
                "data": [],
                "paging": {}
            }
            """;

        MangaSearchResponse response =
                mapper.readValue(json, MangaSearchResponse.class);

        assertNotNull(response.data());
        assertTrue(response.data().isEmpty());
    }
}