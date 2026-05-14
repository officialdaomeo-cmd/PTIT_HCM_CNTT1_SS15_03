package com.bt.bt3ss15.controller;

import org.springframework.web.bind.annotation.RequestParam;

public class OrderController {
    @GetMapping("/orders")
    public String listOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "createdDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            Model model,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        Long userId = userService.getUserId(userDetails); // Lấy ID user đang login
        Page<Order> orders = orderService.getOrders(userId, status, page, size, sortBy, direction);

        model.addAttribute("orders", orders.getContent());
        model.addAttribute("currentPage", orders.getNumber());
        model.addAttribute("totalPages", orders.getTotalPages());

        return "order-list"; // View Thymeleaf/JSP
    }

}
