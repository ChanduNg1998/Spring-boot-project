package com.in28min.project.order.service;

import com.in28min.project.order.Exception.OrderDetailsNotAvailable;
import com.in28min.project.order.model.Orders;
import com.in28min.project.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Orders createOrders(Orders orders) {
        if (orders == null) {
            throw new OrderDetailsNotAvailable("Order or item list is not available");
        }
        return orderRepository.save(orders);
    }

    public List<Orders> fetchOrders() {
        return orderRepository.findAll();
    }

    public Orders fetchOrdersById(int id) {
        Optional<Orders> orders = orderRepository.findById(id);
        return orders.get();
    }
}
