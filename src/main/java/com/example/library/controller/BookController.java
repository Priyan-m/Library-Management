package com.example.library.controller;
import com.example.library.dto.CreateBookRequest;
import com.example.library.model.Book;
import com.example.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService svc;

    public BookController(BookService svc) { this.svc = svc; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@Valid @RequestBody CreateBookRequest req) {
        Book b = new Book(req.getBookName(), req.getGenre());
        return svc.create(b);
    }

    @GetMapping
    public List<Book> getAll() { return svc.getAll(); }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Integer id) { return svc.getById(id); }

    @PutMapping("/{id}")
    public Book update(@PathVariable Integer id, @RequestBody CreateBookRequest req) {
        Book updated = new Book(req.getBookName(), req.getGenre());
        return svc.update(id, updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { svc.delete(id); }
}

