package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.example.controller.api.DefaultApiDelegate;
import com.example.controller.model.CreateOrderRequest;
import com.example.controller.model.CreateOrderResponse;
import com.example.service.OrderService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DefaultApiDelegateImpl implements DefaultApiDelegate {

    private final OrderService orderService;

    @Override
    public ResponseEntity<CreateOrderResponse> postOrder(CreateOrderRequest createOrderRequest) {
        return ResponseEntity.ok(orderService.createOrder(createOrderRequest));
    }

}
