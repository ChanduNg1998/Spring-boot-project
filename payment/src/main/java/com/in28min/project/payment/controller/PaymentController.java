package com.in28min.project.payment.controller;

import com.in28min.project.payment.model.Payment;
import com.in28min.project.payment.service.PaymentService;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private Logger log = LoggerFactory.getLogger(PaymentController.class);

    @Autowired
    private PaymentService paymentService;
    int i=0;
    @PostMapping("/")
    @Retry(name = "sample-api", fallbackMethod = "hardcoreResponse")
    public Payment fetchPayment(@RequestBody Payment payment){
        log.info("No of retry happened : "+i++);
        return paymentService.fetchPaymentDetailsFromOrder(payment);
    }

    public Payment hardcoreResponse(Payment payment,Throwable ex){
        log.error("Fallback triggered due to exception: {}", ex.getMessage());
        return new Payment();
    }
}
