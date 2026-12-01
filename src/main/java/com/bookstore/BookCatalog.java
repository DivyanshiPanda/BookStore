package com.bookstore;

import java.util.ArrayList;
import java.util.List;

public class BookCatalog {
    private static final List<Book> books = new ArrayList<>();

    static {
        books.add(new Book("B101", "The Alchemist", "Paulo Coelho", 350.00));
        books.add(new Book("B102", "Wings of Fire", "A. P. J. Abdul Kalam", 299.00));
        books.add(new Book("B103", "Harry Potter", "J. K. Rowling", 450.00));
        books.add(new Book("B104", "The Hobbit", "J. R. R. Tolkien", 399.00));
    }

    public static List<Book> getAllBooks() {
        return books;
    }

    public static Book getBookById(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }
}
