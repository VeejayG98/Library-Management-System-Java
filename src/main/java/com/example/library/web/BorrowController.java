package com.example.library.web;

import com.example.library.dto.ActiveBorrowResponse;
import com.example.library.dto.CheckoutRequest;
import com.example.library.dto.CheckoutResponse;
import com.example.library.exception.LibraryException;
import com.example.library.model.BorrowRecord;
import com.example.library.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/borrow")
@Validated
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    /**
     * Check out a book
     * POST /api/borrow/checkout
     */
    @PostMapping("/checkout")
    public ResponseEntity<CheckoutResponse> checkoutBook(@Valid @RequestBody CheckoutRequest request) {
        BorrowRecord borrowRecord = borrowService.checkoutBook(request.getUserId(), request.getBookId());
        return ResponseEntity.ok(new CheckoutResponse(borrowRecord));
    }

    /**
     * Return a borrowed book
     * POST /api/borrow/return/{borrowRecordId}
     */
    @PostMapping("/return/{borrowRecordId}")
    public ResponseEntity<BorrowRecord> returnBook(@PathVariable Long borrowRecordId) {
        BorrowRecord borrowRecord = borrowService.returnBook(borrowRecordId);
        return ResponseEntity.ok(borrowRecord);
    }

    /**
     * Get all active borrows for a user
     * GET /api/borrow/user/{userId}/active
     */
    @GetMapping("/user/{userId}/active")
    public ResponseEntity<List<ActiveBorrowResponse>> getUserActiveBorrows(@PathVariable Long userId) {
        List<BorrowRecord> activeBorrows = borrowService.getUserActiveBorrows(userId);
        List<ActiveBorrowResponse> response = activeBorrows.stream()
                .map(record -> new ActiveBorrowResponse(
                        record.getId(),
                        record.getBook().getTitle(),
                        record.getBook().getAuthor(),
                        record.getBook().getIsbn(),
                        record.getUser().getName(),
                        record.getUser().getEmail(),
                        record.getBorrowDate(),
                        record.getDueDate(),
                        record.isOverdue(),
                        record.calculateFine()
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    /**
     * Get overdue books for a user
     * GET /api/borrow/user/{userId}/overdue
     */
    @GetMapping("/user/{userId}/overdue")
    public ResponseEntity<List<BorrowRecord>> getUserOverdueBooks(@PathVariable Long userId) {
        List<BorrowRecord> overdueBooks = borrowService.getUserOverdueBooks(userId);
        return ResponseEntity.ok(overdueBooks);
    }

    /**
     * Get all overdue books in the system (admin/librarian only)
     * GET /api/borrow/overdue
     */
    @GetMapping("/overdue")
    public ResponseEntity<List<BorrowRecord>> getAllOverdueBooks() {
        List<BorrowRecord> overdueBooks = borrowService.getAllOverdueBooks();
        return ResponseEntity.ok(overdueBooks);
    }
}
