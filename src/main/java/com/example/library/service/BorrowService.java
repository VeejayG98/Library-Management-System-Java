package com.example.library.service;

import com.example.library.exception.LibraryException;
import com.example.library.model.Book;
import com.example.library.model.BorrowRecord;
import com.example.library.model.User;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRecordRepository;
import com.example.library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class BorrowService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    // Default loan period in days
    private static final int DEFAULT_LOAN_PERIOD_DAYS = 14;
    
    // Maximum books a user can borrow at once
    private static final int MAX_BOOKS_PER_USER = 5;

    /**
     * Check out a book for a user
     */
    public BorrowRecord checkoutBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new LibraryException("User not found with id: " + userId, "USER_NOT_FOUND"));
        
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new LibraryException("Book not found with id: " + bookId, "BOOK_NOT_FOUND"));

        // Validate checkout
        validateCheckout(user, book);

        // Create borrow record
        LocalDateTime dueDate = LocalDateTime.now().plusDays(DEFAULT_LOAN_PERIOD_DAYS);
        BorrowRecord borrowRecord = new BorrowRecord(user, book, dueDate);
        
        // Update book availability
        book.borrowBook();
        book.setUpdatedAt(LocalDateTime.now());
        
        // Save everything
        bookRepository.save(book);
        return borrowRecordRepository.save(borrowRecord);
    }

    /**
     * Return a borrowed book
     */
    public BorrowRecord returnBook(Long borrowRecordId) {
        BorrowRecord borrowRecord = borrowRecordRepository.findByIdWithBookAndUser(borrowRecordId)
                .orElseThrow(() -> new LibraryException("Borrow record not found with id: " + borrowRecordId, "BORROW_RECORD_NOT_FOUND"));

        if (borrowRecord.isReturned()) {
            throw new LibraryException("Book is already returned", "BOOK_ALREADY_RETURNED");
        }

        // Return the book
        borrowRecord.returnBook();
        borrowRecord.setUpdatedAt(LocalDateTime.now());
        
        // Update book availability - book is now eagerly loaded
        Book book = borrowRecord.getBook();
        book.returnBook();
        book.setUpdatedAt(LocalDateTime.now());
        
        // Save everything
        bookRepository.save(book);
        return borrowRecordRepository.save(borrowRecord);
    }

    /**
     * Get all active borrows for a user
     */
    public List<BorrowRecord> getUserActiveBorrows(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new LibraryException("User not found with id: " + userId, "USER_NOT_FOUND"));
        return borrowRecordRepository.findByUserAndReturnDateIsNull(user);
    }

    /**
     * Get overdue books for a user
     */
    public List<BorrowRecord> getUserOverdueBooks(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new LibraryException("User not found with id: " + userId, "USER_NOT_FOUND"));
        
        List<BorrowRecord> activeBorrows = borrowRecordRepository.findByUserAndReturnDateIsNull(user);
        return activeBorrows.stream()
                .filter(BorrowRecord::isOverdue)
                .toList();
    }

    /**
     * Get all overdue books in the system
     */
    public List<BorrowRecord> getAllOverdueBooks() {
        return borrowRecordRepository.findOverdueRecords(LocalDateTime.now());
    }

    /**
     * Validate if a user can checkout a book
     */
    private void validateCheckout(User user, Book book) {
        // Check if book is available
        if (!book.isAvailable()) {
            throw new LibraryException("Book '" + book.getTitle() + "' is not available for checkout", "BOOK_NOT_AVAILABLE");
        }

        // Check if user has reached maximum book limit
        List<BorrowRecord> activeBorrows = borrowRecordRepository.findByUserAndReturnDateIsNull(user);
        if (activeBorrows.size() >= MAX_BOOKS_PER_USER) {
            throw new LibraryException("User has reached the maximum limit of " + MAX_BOOKS_PER_USER + " borrowed books", "MAX_BOOKS_LIMIT_REACHED");
        }

        // Check if user already has this book borrowed
        boolean alreadyBorrowed = activeBorrows.stream()
                .anyMatch(record -> record.getBook().getId().equals(book.getId()));
        if (alreadyBorrowed) {
            throw new LibraryException("User already has this book borrowed", "BOOK_ALREADY_BORROWED");
        }

        // Check if user has overdue books
        boolean hasOverdue = activeBorrows.stream()
                .anyMatch(BorrowRecord::isOverdue);
        if (hasOverdue) {
            throw new LibraryException("User has overdue books and cannot checkout new books", "USER_HAS_OVERDUE_BOOKS");
        }
    }
}
