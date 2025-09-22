package com.cybersoft.jpap2.controller;

import com.cybersoft.jpap2.entity.Order;
import com.cybersoft.jpap2.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;


    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        if (order.getCreatedAt() == null) {
            order.setCreatedAt(LocalDateTime.now()); // default thời gian hiện tại
        }
        return orderService.save(order);
    }

    @GetMapping("/search")
    public List<Order> getOrdersByDateRange(@RequestParam String startDt,
                                            @RequestParam String endDt) {
        LocalDateTime startDate = LocalDateTime.parse(startDt);
        LocalDateTime endDate = LocalDateTime.parse(endDt);
        return orderService.getOrdersBetweenDates(startDate, endDate);
    }

    @GetMapping("/top")
    public List<Order> getTopOrders() {
        return orderService.getTopOrders();
    }
}
