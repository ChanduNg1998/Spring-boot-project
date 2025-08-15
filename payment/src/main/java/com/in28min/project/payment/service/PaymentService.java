package com.in28min.project.payment.service;

import com.in28min.project.payment.Exception.PaymentDetailsNotAvailable;
import com.in28min.project.payment.common.Orders;
import com.in28min.project.payment.model.Payment;
import com.in28min.project.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment fetchPaymentDetailsFromOrder(Payment payment){
        ResponseEntity<List<Orders>> order = restTemplate.exchange("http://localhost:8765/orders/", HttpMethod.GET,null, new ParameterizedTypeReference<List<Orders>>() {});
        List<Orders> orders = order.getBody();
        if(orders!=null){
            payment.setPrice(orders.get(0).getPrice());
            return paymentRepository.save(payment);
        }else{
            throw new PaymentDetailsNotAvailable("Payment Details not available to fetch");
        }
    }
}
