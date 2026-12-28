package com.example.Internship_skillme.web;

import com.example.Internship_skillme.entity.Order;
import com.example.Internship_skillme.entity.OrderItem;
import com.example.Internship_skillme.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody List<OrderLineRequest> lines) {
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(orderService.placeOrder(lines)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Integer id) {
        return ResponseEntity.ok(toResponse(orderService.findById(id)));
    }

    private OrderResponse toResponse(Order order) {
        List<OrderItemResponse> items = order.getItems().stream()
                .map(this::toResponse)
                .toList();
        return new OrderResponse(order.getId(), order.getStatus(), items, order.getTotal());
    }

    private OrderItemResponse toResponse(OrderItem item) {
        return new OrderItemResponse(item.getProduct().getId(), item.getQuantity(), item.getPriceAtPurchase());
    }
}
