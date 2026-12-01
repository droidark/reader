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

    // Builder
    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;
        private String key;
        private String cover;
        private String format;
        private Demography demography;
        private PublicationType type;
        private String frequency;
        private PublicationStatus status;
        private Integer totalIssues;
        private LocalDate releaseDate;
        private List<String> genres;
        private List<Author> authors;
        private List<Item> issues;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder key(String key) {
            this.key = key;
            return this;
        }

        public Builder cover(String cover) {
            this.cover = cover;
            return this;
        }

        public Builder format(String format) {
            this.format = format;
            return this;
        }

        public Builder demography(Demography demography) {
            this.demography = demography;
            return this;
        }

        public Builder type(PublicationType type) {
            this.type = type;
            return this;
        }

        public Builder frequency(String frequency) {
            this.frequency = frequency;
            return this;
        }

        public Builder status(PublicationStatus status) {
            this.status = status;
            return this;
        }

        public Builder totalIssues(Integer totalIssues) {
            this.totalIssues = totalIssues;
            return this;
        }

        public Builder releaseDate(LocalDate releaseDate) {
            this.releaseDate = releaseDate;
            return this;
        }

        public Builder genres(List<String> genres) {
            this.genres = genres;
            return this;
        }

        public Builder author(List<Author> authors) {
            this.authors = authors;
            return this;
        }

        public Builder issues(List<Item> issues) {
            this.issues = issues;
            return this;
        }

        public Title build() {
            return new Title(name,
                    key,
                    cover,
                    format,
                    demography,
                    type,
                    frequency,
                    status,
                    totalIssues,
                    releaseDate,
                    genres,
                    authors,
                    issues);
        }
    }
}
