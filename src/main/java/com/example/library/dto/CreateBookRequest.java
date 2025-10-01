package com.example.library.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateBookRequest {
    @NotBlank
    private String bookName;

    private String genre;

    // getters/setters
    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
}
