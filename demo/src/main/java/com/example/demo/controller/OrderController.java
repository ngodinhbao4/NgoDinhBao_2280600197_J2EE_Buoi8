package com.example.demo.controller;

import com.example.demo.model.CartItem;
import com.example.demo.model.Order;
import com.example.demo.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    private static final String CART_SESSION_KEY = "cart";

    @GetMapping("/checkout")
    public String showCheckout(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }
        double total = cart.values().stream().mapToDouble(CartItem::getSubtotal).sum();
        model.addAttribute("cartItems", cart.values());
        model.addAttribute("total", total);
        return "order/checkout";
    }

    @PostMapping("/place")
    public String placeOrder(@RequestParam String customerName,
            HttpSession session,
            Model model,
            Principal principal) {
        @SuppressWarnings("unchecked")
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }

        if (customerName == null || customerName.trim().isEmpty()) {
            customerName = principal != null ? principal.getName() : "Khách";
        }

        Order order = orderService.checkout(customerName, cart);
        session.removeAttribute(CART_SESSION_KEY);

        model.addAttribute("order", order);
        return "order/order-success";
    }
}
