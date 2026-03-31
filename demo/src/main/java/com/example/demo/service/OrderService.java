package com.example.demo.service;

import com.example.demo.model.Order;
import com.example.demo.model.OrderDetail;
import com.example.demo.model.Product;
import com.example.demo.model.CartItem;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.OrderDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Autowired
    private ProductService productService;

    @Transactional
    public Order checkout(String customerName, Map<Long, CartItem> cart) {
        if (cart == null || cart.isEmpty())
            return null;

        double totalAmount = cart.values().stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();

        Order order = new Order();
        order.setCustomerName(customerName);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(totalAmount);
        order = orderRepository.save(order);

        List<OrderDetail> details = new ArrayList<>();
        for (CartItem item : cart.values()) {
            Product product = productService.findById(item.getProductId());
            if (product != null) {
                OrderDetail detail = new OrderDetail();
                detail.setOrder(order);
                detail.setProduct(product);
                detail.setQuantity(item.getQuantity());
                detail.setPrice(item.getPrice());
                details.add(detail);
            }
        }
        orderDetailRepository.saveAll(details);
        order.setOrderDetails(details);

        return order;
    }
}
