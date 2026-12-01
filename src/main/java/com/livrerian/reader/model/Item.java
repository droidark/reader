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

    // Builder

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;
        private String link;
        private Integer number;
        private Integer pages;
        private Double price;
        private Double digitalPrice;
        private String cover;
        private String shortDescription;
        private Integer edition;
        private Boolean variant;
        private LocalDate date;
        private String isbn;
        private String currency;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder link(String link) {
            this.link = link;
            return this;
        }

        public Builder number(Integer number) {
            this.number = number;
            return this;
        }

        public Builder pages(Integer pages) {
            this.pages = pages;
            return this;
        }

        public Builder price(Double price) {
            this.price = price;
            return this;
        }

        public Builder digitalPrice(Double digitalPrice) {
            this.digitalPrice = digitalPrice;
            return this;
        }

        public Builder cover(String cover) {
            this.cover = cover;
            return this;
        }

        public Builder shortDescription(String shortDescription) {
            this.shortDescription = shortDescription;
            return this;
        }

        public Builder edition(Integer edition) {
            this.edition = edition;
            return this;
        }

        public Builder variant(Boolean variant) {
            this.variant = variant;
            return this;
        }

        public Builder date(LocalDate date) {
            this.date = date;
            return this;
        }

        public Builder isbn(String isbn) {
            this.isbn = isbn;
            return this;
        }

        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        public Item build() {
            return new Item(name,
                    link,
                    number,
                    pages,
                    price,
                    digitalPrice,
                    cover,
                    shortDescription,
                    edition,
                    variant,
                    date,
                    isbn,
                    currency);
        }
    }
}
