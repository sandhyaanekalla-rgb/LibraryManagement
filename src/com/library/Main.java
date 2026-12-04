package com.library;

public class Main {
    public static void main(String[] args) {

        LibraryService library = new LibraryService();

        library.addBook(new Book(1, "Java", "James Gosling"));
        library.addBook(new Book(2, "Python", "Guido"));

        library.addMember(new Member(101, "Rahul"));

        library.displayBooks();
    }
}