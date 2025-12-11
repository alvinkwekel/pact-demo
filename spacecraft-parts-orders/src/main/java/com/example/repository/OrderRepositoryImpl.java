package com.example.repository;

import org.springframework.stereotype.Repository;

import com.example.model.Order;

import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
public class OrderRepositoryImpl implements OrderRepository {

        @Override
        public void save(Order order) {
                log.info("Order stored");
        }
}
