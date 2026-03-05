package com.library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new Book("Harry Potter", "J.K. Rowling", 2001));
        library.addBook(new Book("Clean Code", "Robert Martin", 2008));
        library.addBook(new EBook("Java Programming", "James Gosling", 1995, "PDF"));
        library.showBooks();
    }
}