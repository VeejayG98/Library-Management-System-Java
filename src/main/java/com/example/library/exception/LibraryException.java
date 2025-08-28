package com.example.library.exception;

public class LibraryException extends RuntimeException {
    
    private final String errorCode;
    
    public LibraryException(String message) {
        super(message);
        this.errorCode = "LIBRARY_ERROR";
    }
    
    public LibraryException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public LibraryException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "LIBRARY_ERROR";
    }
    
    public String getErrorCode() {
        return errorCode;
    }
}
