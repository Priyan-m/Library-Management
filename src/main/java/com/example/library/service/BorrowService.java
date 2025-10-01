package com.example.library.service;

import com.example.library.dto.BorrowRequest;
import com.example.library.dto.ReturnRequest;
import com.example.library.exception.InvalidOperationException;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.model.Book;
import com.example.library.model.BorrowRecord;
import com.example.library.model.User;
import com.example.library.repo.BorrowRecordRepository;
import com.example.library.repo.BookRepository;
import com.example.library.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowService {
    private final BorrowRecordRepository borrowRepo;
    private final UserRepository userRepo;
    private final BookRepository bookRepo;

    public BorrowService(BorrowRecordRepository borrowRepo, UserRepository userRepo, BookRepository bookRepo) {
        this.borrowRepo = borrowRepo;
        this.userRepo = userRepo;
        this.bookRepo = bookRepo;
    }

    @Transactional
    public BorrowRecord borrowBook(BorrowRequest req) {
        if (req.getUserId() == null || req.getBookId() == null)
            throw new InvalidOperationException("userId and bookId are required");

        User user = userRepo.findById(req.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + req.getUserId()));
        Book book = bookRepo.findById(req.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + req.getBookId()));

        if (borrowRepo.existsByBookIdAndReturnDateIsNull(req.getBookId()))
            throw new InvalidOperationException("Book already borrowed: " + req.getBookId());

        LocalDate date = req.getBorrowDate() != null ? req.getBorrowDate() : LocalDate.now();
        return borrowRepo.save(new BorrowRecord(user, book, date));
    }

    @Transactional
    public BorrowRecord returnBook(ReturnRequest req) {
        if (req.getUserId() == null || req.getBookId() == null)
            throw new InvalidOperationException("userId and bookId are required");

        BorrowRecord rec = borrowRepo.findByUserIdAndBookIdAndReturnDateIsNull(req.getUserId(), req.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Active borrow not found"));

        LocalDate ret = req.getReturnDate() != null ? req.getReturnDate() : LocalDate.now();
        if (ret.isBefore(rec.getBorrowDate()))
            throw new InvalidOperationException("Return date cannot be before borrow date");

        rec.setReturnDate(ret);
        return borrowRepo.save(rec);
    }

    public List<BorrowRecord> getAll() { return borrowRepo.findAll(); }
}
