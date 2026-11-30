package com.livrerian.reader.model;

import java.time.LocalDate;

/**
 * An individual volume belonging to a publisher's edition of a series.
 */
public record Item(String name,
                   String link,
                   Integer number,
                   Integer pages,
                   Double price,
                   Double digitalPrice,
                   String cover,
                   String shortDescription,
                   Integer edition,
                   Boolean variant,
                   LocalDate date,
                   String isbn,
                   String currency) {
}
