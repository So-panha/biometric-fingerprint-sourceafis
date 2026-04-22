package com.learn.fingerprint_sourceafis.Exceptions;

import com.learn.fingerprint_sourceafis.Commons.ErrorDetails;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundExceptionCustom.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFound(NotFoundExceptionCustom ex) {

        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setMessage(ex.getMessage());
        errorDetails.setCode(String.valueOf(HttpStatus.NOT_FOUND.value()));
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(BadRequestExceptionCustom.class)
    public ResponseEntity<ErrorDetails> handleBadRequest(BadRequestExceptionCustom ex) {

        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setMessage(ex.getMessage());
        errorDetails.setCode(String.valueOf(HttpStatus.BAD_REQUEST.value()));
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);

    }

}
