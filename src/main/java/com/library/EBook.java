package com.library;

public class EBook extends Book {
    String format;

    public EBook(String name, String author, int year, String format) {
        super(name, author, year);
        this.format = format;
    }

    public String getFormat() {
        return format;
    }
}
