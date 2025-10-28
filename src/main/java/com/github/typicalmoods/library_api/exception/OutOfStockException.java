package com.github.typicalmoods.library_api.exception;

public class OutOfStockException extends RuntimeException {
    public OutOfStockException(String message) {
        super(message);
    }
    
    public OutOfStockException(Long bookId) {
        super("Book with id " + bookId + " is out of stock");
    }
}
