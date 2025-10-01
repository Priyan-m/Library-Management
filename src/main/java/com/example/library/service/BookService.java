package com.example.library.service;

import com.example.library.exception.ResourceNotFoundException;
import com.example.library.model.Book;
import com.example.library.repo.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private final BookRepository repo;
    public BookService(BookRepository repo) { this.repo = repo; }

    public Book create(Book b) { return repo.save(b); }
    public List<Book> getAll() { return repo.findAll(); }

    public Book getById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
    }

    public Book update(Integer id, Book updated) {
        Book b = getById(id);
        b.setBookName(updated.getBookName());
        b.setGenre(updated.getGenre());
        return repo.save(b);
    }

    public void delete(Integer id) { repo.delete(getById(id)); }
}
