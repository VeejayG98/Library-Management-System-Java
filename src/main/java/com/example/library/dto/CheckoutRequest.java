package com.example.library.dto;

import jakarta.validation.constraints.NotNull;

public class CheckoutRequest {
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotNull(message = "Book ID is required")
    private Long bookId;
    
    // Default constructor
    public CheckoutRequest() {}
    
    // Constructor with parameters
    public CheckoutRequest(Long userId, Long bookId) {
        this.userId = userId;
        this.bookId = bookId;
    }
    
    // Getters and Setters
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public Long getBookId() {
        return bookId;
    }
    
    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
}
