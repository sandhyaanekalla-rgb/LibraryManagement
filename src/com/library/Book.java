package com.library;

public class Book {
    int id;
    String title;
    String author;
    boolean available = true;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        System.out.println("changes here in website");
    }

}
