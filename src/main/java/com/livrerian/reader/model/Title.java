package com.livrerian.reader.model;

import java.time.LocalDate;
import java.util.List;

/**
 * A publisher's edition of a series and the volumes Reader found for it.
 */
public record Title(String name,
                    String key,
                    String cover,
                    String format,
                    Demography demography,
                    PublicationType type,
                    String frequency,
                    PublicationStatus status,
                    Integer totalIssues,
                    LocalDate releaseDate,
                    List<String> genres,
                    List<Author> authors,
                    List<Item> issues) {
}
