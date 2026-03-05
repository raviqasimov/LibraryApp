package com.library;

import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();
    public void addBook(Book book){
        books.add(book);
    }
    public void showBooks(){
        for (Book book : books){
            System.out.println(book.getName() + "-" + book.getAuthor() + "-" + book.getYear());
        }
    }
}
