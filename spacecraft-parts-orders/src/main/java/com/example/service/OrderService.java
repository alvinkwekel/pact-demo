package com.example.service;

import com.example.controller.model.CreateOrderRequest;
import com.example.controller.model.CreateOrderResponse;

public interface OrderService {

    CreateOrderResponse createOrder(CreateOrderRequest r);

}
