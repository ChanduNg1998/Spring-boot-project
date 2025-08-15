package com.in28min.project.order.Error;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class CustomisedResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public final ResponseEntity<OrderError> handleAllOrderException(Exception ex, WebRequest request){
        OrderError orderError = new OrderError(LocalDateTime.now(),ex.getMessage(),request.getDescription(false));
        return new ResponseEntity<>(orderError, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        OrderError orderError = new OrderError(LocalDateTime.now(),"Error in field : "+ex.getFieldError().getDefaultMessage(),request.getDescription(false));
        return new ResponseEntity<>(orderError, HttpStatus.BAD_REQUEST);
    }
}
