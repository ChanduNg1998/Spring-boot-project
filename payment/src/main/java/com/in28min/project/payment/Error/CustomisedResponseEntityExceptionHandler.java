package com.in28min.project.payment.Error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class CustomisedResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public final ResponseEntity<Object> handleAllPaymentException(Exception ex, WebRequest request) throws Exception {
        PaymentError paymentError = new PaymentError(LocalDateTime.now(),ex.getMessage(),request.getDescription(false));
        return new ResponseEntity<>(paymentError, HttpStatus.BAD_REQUEST);
    }

    }
