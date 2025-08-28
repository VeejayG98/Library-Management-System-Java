package com.example.library.dto;

import java.time.LocalDateTime;

public class ActiveBorrowResponse {
    
    private Long borrowRecordId;
    private String bookTitle;
    private String bookAuthor;
    private String bookIsbn;
    private String userName;
    private String userEmail;
    private LocalDateTime borrowDate;
    private LocalDateTime dueDate;
    private boolean isOverdue;
    private double fineAmount;
    
    // Default constructor
    public ActiveBorrowResponse() {}
    
    // Constructor with all fields
    public ActiveBorrowResponse(Long borrowRecordId, String bookTitle, String bookAuthor, 
                               String bookIsbn, String userName, String userEmail,
                               LocalDateTime borrowDate, LocalDateTime dueDate,
                               boolean isOverdue, double fineAmount) {
        this.borrowRecordId = borrowRecordId;
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookIsbn = bookIsbn;
        this.userName = userName;
        this.userEmail = userEmail;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.isOverdue = isOverdue;
        this.fineAmount = fineAmount;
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
    
    public String getBookAuthor() {
        return bookAuthor;
    }
    
    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
    }
    
    public String getBookIsbn() {
        return bookIsbn;
    }
    
    public void setBookIsbn(String bookIsbn) {
        this.bookIsbn = bookIsbn;
    }
    
    public String getUserName() {
        return userName;
    }
    
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public String getUserEmail() {
        return userEmail;
    }
    
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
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
    
    public boolean isOverdue() {
        return isOverdue;
    }
    
    public void setOverdue(boolean overdue) {
        isOverdue = overdue;
    }
    
    public double getFineAmount() {
        return fineAmount;
    }
    
    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }
}
