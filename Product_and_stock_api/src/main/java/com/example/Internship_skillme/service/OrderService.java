package com.example.Internship_skillme.service;

import com.example.Internship_skillme.entity.Order;
import com.example.Internship_skillme.entity.OrderItem;
import com.example.Internship_skillme.entity.Product;
import com.example.Internship_skillme.repository.OrderRepository;
import com.example.Internship_skillme.repository.ProductRepository;
import com.example.Internship_skillme.web.OrderLineRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class OrderService {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Order placeOrder(List<OrderLineRequest> lines) {
        if (lines == null || lines.isEmpty()) {
            throw new OrderRejectedException("An order must contain at least one item.");
        }

        Map<Integer, Integer> quantitiesByProduct = new LinkedHashMap<>();
        for (OrderLineRequest line : lines) {
            if (line == null || line.productId() == null || line.quantity() == null || line.quantity() <= 0) {
                throw new OrderRejectedException("Each order item must have a product ID and positive quantity.");
            }
            try {
                quantitiesByProduct.merge(line.productId(), line.quantity(), Math::addExact);
            } catch (ArithmeticException exception) {
                throw new OrderRejectedException("Combined product quantity is too large.");
            }
        }

        Map<Integer, Product> products = new LinkedHashMap<>();
        for (Map.Entry<Integer, Integer> entry : quantitiesByProduct.entrySet()) {
            Product product = productRepository.findByIdForUpdate(entry.getKey())
                    .orElseThrow(() -> new OrderRejectedException(
                            "Product ID " + entry.getKey() + " was not found."));
            if (product.getStockQuantity() < entry.getValue()) {
                throw new OrderRejectedException("Insufficient stock for product ID " + entry.getKey() + ".");
            }
            products.put(entry.getKey(), product);
        }

        Order order = new Order();
        for (Map.Entry<Integer, Integer> entry : quantitiesByProduct.entrySet()) {
            Product product = products.get(entry.getKey());
            product.decreaseStock(entry.getValue());
            order.addItem(new OrderItem(product, entry.getValue()));
        }
        order.complete();
        return orderRepository.save(order);
    }

    public Order findById(Integer id) {
        return orderRepository.findByIdWithItems(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order ID " + id + " was not found."));
    }
}
