package com.example.library.controller;

import com.example.library.dto.BorrowRequest;
import com.example.library.dto.ReturnRequest;
import com.example.library.model.BorrowRecord;
import com.example.library.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {
    private final BorrowService svc;

    public BorrowController(BorrowService svc) { this.svc = svc; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BorrowRecord borrowBook(@Valid @RequestBody BorrowRequest req) {
        return svc.borrowBook(req);
    }

    @PostMapping("/return")
    public BorrowRecord returnBook(@Valid @RequestBody ReturnRequest req) {
        return svc.returnBook(req);
    }

    @GetMapping
    public List<BorrowRecord> getAll() {
        return svc.getAll();
    }
}
