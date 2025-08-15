package com.in28min.project.order.controller;

import com.in28min.project.order.model.Orders;
import com.in28min.project.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/")
    public Orders createOrders(@RequestBody @Valid Orders orders){

        return orderService.createOrders(orders);
    }

    @GetMapping("/")
    public List<Orders> fetchOrders(){
        return orderService.fetchOrders();
    }

    @GetMapping("/{id}")
    public Orders fetchOrders(@PathVariable int id){
        return orderService.fetchOrdersById(id);
    }
}
