package com.bt.bt3ss15.repository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByUserIdAndStatus(Long userId, String status, Pageable pageable);
}
