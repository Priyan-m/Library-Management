package com.example.library.repo;

import com.example.library.model.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Integer> {
    boolean existsByBookIdAndReturnDateIsNull(Integer bookId);
    Optional<BorrowRecord> findByUserIdAndBookIdAndReturnDateIsNull(Integer userId, Integer bookId);
}
