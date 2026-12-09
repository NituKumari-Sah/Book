package com.example.Book.Controller;

import com.example.Book.Entity.ErrorResponse;
import com.example.Book.exception.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException exception){
        ErrorResponse error = new ErrorResponse(LocalDateTime.now(), exception.getMessage(), "Book Not Found");
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ArrayIndexOutOfBoundsException.class)
    public ResponseEntity<?> handleProductNotFoundException(ArrayIndexOutOfBoundsException exception){
        ErrorResponse error = new ErrorResponse(LocalDateTime.now(), exception.getMessage(), "Book Not Found");
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
