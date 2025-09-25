package com.app.nafaixa.exceptions;


import com.app.nafaixa.exceptions.custom.ExternalException;
import com.app.nafaixa.exceptions.custom.InternalApiException;
import com.app.nafaixa.exceptions.custom.LoginApiException;
import com.app.nafaixa.exceptions.custom.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@ControllerAdvice
public class ExceptionHandlerController extends ResponseEntityExceptionHandler {


    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ExceptionErrorMessage> NotFoundException(NotFoundException e){
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ExceptionErrorMessage(timestamp, HttpStatus.NOT_FOUND, e.getMessage()));
    }

    @ExceptionHandler(LoginApiException.class)
    public ResponseEntity<ExceptionErrorMessage> LoginException(LoginApiException e){
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ExceptionErrorMessage(timestamp,HttpStatus.UNAUTHORIZED, e.getMessage()));
    }

    @ExceptionHandler(InternalApiException.class)
    public ResponseEntity<ExceptionErrorMessage> InternallException(InternalApiException e){
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ExceptionErrorMessage(timestamp,HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage()));
    }

    @ExceptionHandler(ExternalException.class)
    public ResponseEntity<ExceptionErrorMessage> ExternalException(ExternalException e){
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ExceptionErrorMessage(timestamp, HttpStatus.BAD_REQUEST, e.getMessage()));
    }
}
