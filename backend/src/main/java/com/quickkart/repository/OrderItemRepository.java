package com.quickkart.repository;

import com.quickkart.entity.Order;
import com.quickkart.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrder(Order order);

    // Find order items where the product's vendor has the given id
    List<OrderItem> findByProductVendorId(Long vendorId);
}
