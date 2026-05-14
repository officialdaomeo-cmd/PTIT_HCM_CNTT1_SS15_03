package com.bt.bt3ss15.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrders(Long userId, String status, int page, int size, String sortBy, String direction) {
        if (page < 0) page = 0;
        if (size <= 0) size = 10; // mặc định 10 đơn/trang

        List<String> allowedSort = List.of("createdDate", "totalPrice");
        if (!allowedSort.contains(sortBy)) {
            sortBy = "createdDate"; // mặc định
            direction = "desc";
        }

        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        if (status == null || status.equalsIgnoreCase("ALL")) {
            return orderRepository.findByUserId(userId, pageable);
        } else {
            return orderRepository.findByUserIdAndStatus(userId, status, pageable);
        }
    }
}