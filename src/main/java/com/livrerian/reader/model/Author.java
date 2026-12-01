package com.livrerian.reader.model;

import java.util.List;

/**
 * Represents an author of a series, including their name and roles.
 */
public record Author(String name, List<ContributorRole> roles) {

    // Builder
    public static Builder builder() {
        return new Builder();
    }
    public static final class Builder {
        private String name;
        private List<ContributorRole> roles;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder roles(List<ContributorRole> roles) {
            this.roles = roles;
            return this;
        }

        public Author build() {
            return new Author(name, roles);
        }
    }
}
