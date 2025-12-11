package com.example.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.controller.model.CreateOrderRequest;
import com.example.controller.model.CreateOrderRequestLinesInner;
import com.example.controller.model.CreateOrderRequestLinesInnerProduct;
import com.example.controller.model.CreateOrderResponse;
import com.example.controller.model.CreateOrderResponseLinesInner;
import com.example.controller.model.CreateOrderResponseLinesInnerProduct;
import com.example.model.Order;
import com.example.repository.OrderRepository;
import com.example.service.dto.Product;
import com.github.f4b6a3.ulid.UlidCreator;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${products-api.base-url}")
    @Setter
    String baseUrl;

    @Override
    public CreateOrderResponse createOrder(CreateOrderRequest r) {

        List<CreateOrderResponseLinesInner> respLines = new ArrayList<>();
        for (CreateOrderRequestLinesInner reqLine : r.getLines()) {

            final CreateOrderRequestLinesInnerProduct product = reqLine.getProduct();
            final Integer quantity = reqLine.getQuantity();

            if (product == null || product.getId() == null) {
                throw new IllegalArgumentException("Product is null");
            }
            if (quantity == null) {
                throw new IllegalArgumentException("Quantity is null");
            }

            final String url = "%s/%s".formatted(baseUrl, product.getId());
            if (url == null) {
                throw new IllegalArgumentException("Url is null");
            }

            Product p = restTemplate.getForEntity(url, Product.class).getBody();

            if (p == null) {
                throw new IllegalArgumentException("Product not found");
            }

            String[] nameParts = p.name().split(" - ");
            String vendor = nameParts[0];
            String productName = nameParts[1];

            if (quantity < p.stock()) {
                log.warn("Product %s is not in stock".formatted(p.id()));
            }

            var respLine = new CreateOrderResponseLinesInner();
            respLine.setId(UlidCreator.getUlid().toString());
            var respProduct = new CreateOrderResponseLinesInnerProduct();
            respProduct.setId(p.id());
            respProduct.setName(productName);
            respProduct.setVendor(vendor);
            respLine.setProduct(respProduct);
            respLine.setQuantity(reqLine.getQuantity());
            respLines.add(respLine);
        }

        var respOrder = new CreateOrderResponse();
        respOrder.setId(UlidCreator.getUlid().toString());
        respOrder.setLines(respLines);

        orderRepository.save(new Order());
        return respOrder;
    }

}
