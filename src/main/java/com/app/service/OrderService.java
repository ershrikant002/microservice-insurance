package com.app.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.config.PolicyClient;
import com.app.config.UserClient;
import com.app.dto.OrderResponseDTO;
import com.app.dto.PolicyDTO;
import com.app.dto.UserDTO;
import com.app.entity.Order;
import com.app.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private UserClient userClient;
    @Autowired private PolicyClient policyClient;

    public Order placeOrder(Long userId, Long policyId) {
        PolicyDTO policy = policyClient.getPolicyById(policyId);

        Order order = Order.builder()
                .orderNumber(UUID.randomUUID().toString())
                .orderDate(LocalDate.now())
                .status("CONFIRMED")
                .amount(policy.getPremium())
                .userId(userId)
                .policyId(policyId)
                .build();

        return orderRepository.save(order);
    }

    public List<OrderResponseDTO> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId).stream().map(order -> {
            UserDTO user = userClient.getUserById(order.getUserId());
            PolicyDTO policy = policyClient.getPolicyById(order.getPolicyId());

            return OrderResponseDTO.builder()
                    .orderNumber(order.getOrderNumber())
                    .orderDate(order.getOrderDate())
                    .status(order.getStatus())
                    .amount(order.getAmount())
                    .user(user)
                    .policy(policy)
                    .build();
        }).collect(Collectors.toList());
    }
}

