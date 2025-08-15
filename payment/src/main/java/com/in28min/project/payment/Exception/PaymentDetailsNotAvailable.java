package com.in28min.project.payment.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PaymentDetailsNotAvailable extends RuntimeException{

    public PaymentDetailsNotAvailable(String message){
        super(message);
    }

}
