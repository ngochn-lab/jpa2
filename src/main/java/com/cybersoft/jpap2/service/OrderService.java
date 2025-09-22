package com.cybersoft.jpap2.service;

import com.cybersoft.jpap2.entity.Order;
import com.cybersoft.jpap2.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Order save(Order order) {
        return orderRepository.save(order);
    }

    public List<Order> getOrdersBetweenDates(LocalDateTime start, LocalDateTime end) {
        return orderRepository.findByDateRange(start, end);
    }

    public List<Order> getTopOrders() {
        return orderRepository.findTop5ByOrderByTotalAmountDesc();
    }
}
