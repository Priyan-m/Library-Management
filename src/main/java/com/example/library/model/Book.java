package com.example.library.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String bookName;
    private String genre;

    public Book() {}

    public Book(String bookName, String genre) {
        this.bookName = bookName;
        this.genre = genre;
    }

    // getters / setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
}
