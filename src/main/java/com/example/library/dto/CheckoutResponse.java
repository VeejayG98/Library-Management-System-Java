package com.example.library.dto;

import com.example.library.model.BorrowRecord;
import java.time.LocalDateTime;

public class CheckoutResponse {
    
    private Long borrowRecordId;
    private String bookTitle;
    private String userName;
    private LocalDateTime borrowDate;
    private LocalDateTime dueDate;
    private String message;
    
    // Default constructor
    public CheckoutResponse() {}
    
    // Constructor from BorrowRecord
    public CheckoutResponse(BorrowRecord borrowRecord) {
        this.borrowRecordId = borrowRecord.getId();
        this.bookTitle = borrowRecord.getBook().getTitle();
        this.userName = borrowRecord.getUser().getName();
        this.borrowDate = borrowRecord.getBorrowDate();
        this.dueDate = borrowRecord.getDueDate();
        this.message = "Book successfully checked out";
    }
    
    // Constructor with custom message
    public CheckoutResponse(BorrowRecord borrowRecord, String message) {
        this(borrowRecord);
        this.message = message;
    }
    
    // Getters and Setters
    public Long getBorrowRecordId() {
        return borrowRecordId;
    }
    
    public void setBorrowRecordId(Long borrowRecordId) {
        this.borrowRecordId = borrowRecordId;
    }
    
    public String getBookTitle() {
        return bookTitle;
    }
    
    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }
    
    public String getUserName() {
        return userName;
    }
    
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }
    
    public void setBorrowDate(LocalDateTime borrowDate) {
        this.borrowDate = borrowDate;
    }
    
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
}
