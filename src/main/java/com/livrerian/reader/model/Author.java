package com.livrerian.reader.model;

import java.util.List;

/**
 * Represents an author of a series, including their name and roles.
 */
public record Author(String name, List<ContributorRole> roles) {
}
