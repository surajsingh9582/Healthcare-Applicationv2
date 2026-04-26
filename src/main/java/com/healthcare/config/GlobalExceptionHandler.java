package com.healthcare.config;

import com.healthcare.dto.exceptionDto.ErrorResponse;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(UserNotFoundException exceptionHandling){
        ErrorResponse er=new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                exceptionHandling.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(er,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(IllegalArgumentException ex){
        ErrorResponse er=new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(er,HttpStatus.BAD_REQUEST);
    }
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex){
        ErrorResponse er=new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(er,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
