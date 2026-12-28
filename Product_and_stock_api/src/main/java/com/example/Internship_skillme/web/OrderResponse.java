package com.example.Internship_skillme.web;

import com.example.Internship_skillme.entity.Order;

import java.util.List;

public record OrderResponse(Integer id, Order.Status status, List<OrderItemResponse> items, double total) {
}
