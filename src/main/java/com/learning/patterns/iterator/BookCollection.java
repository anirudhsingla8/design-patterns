package com.learning.patterns.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Iterator Pattern - Provides sequential access to elements without exposing underlying structure
public class BookCollection implements Iterable<Book> {
    private List<Book> books;
    
    public BookCollection() {
        this.books = new ArrayList<>();
    }
    
    public void addBook(Book book) {
        books.add(book);
    }
    
    @Override
    public Iterator<Book> iterator() {
        return new BookIterator(books);
    }
    
    // Custom Iterator implementation
    public static class BookIterator implements Iterator<Book> {
        private List<Book> books;
        private int position = 0;
        
        public BookIterator(List<Book> books) {
            this.books = books;
        }
        
        @Override
        public boolean hasNext() {
            return position < books.size();
        }
        
        @Override
        public Book next() {
            if (hasNext()) {
                return books.get(position++);
            }
            return null;
        }
    }
}

// Book class
class Book {
    private String title;
    private String author;
    private int year;
    
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
    
    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', year=" + year + "}";
    }
}
