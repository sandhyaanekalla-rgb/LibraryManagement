package com.library;

import java.util.ArrayList;

public class LibraryService {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member registered!");
    }

    public void displayBooks() {
        for (Book book : books) {
            System.out.println(
                    book.id + " " + book.title + " " +
                            book.author + " " + book.available
            );
        }
    }
}