package com.example;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.example.controller.model.CreateOrderRequest;
import com.example.controller.model.CreateOrderRequestLinesInner;
import com.example.controller.model.CreateOrderRequestLinesInnerProduct;
import com.example.controller.model.CreateOrderResponse;
import com.example.controller.model.CreateOrderResponseLinesInner;
import com.example.controller.model.CreateOrderResponseLinesInnerProduct;
import com.example.repository.OrderRepository;
import com.example.service.OrderServiceImpl;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactDslJsonBody;
import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit5.PactConsumerTest;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;

@PactConsumerTest
public class ConsumerPactTest {

    @Pact(provider = "ProviderTeam", consumer = "ConsumerTeam")
    public V4Pact definePactTest(PactDslWithProvider builder) {
        var params = new HashMap<String, Object>();
        // params.put("state_id", "Stock.Available.Read");

        var productBody = new PactDslJsonBody()
                .stringType("id")
                .stringMatcher("name", "[\\w ]+ - [\\w ]+", "AstroForge - Quantum Stabilizer Core")
                .stringType("description", "Advanced quantum stabilization unit for FTL drives")
                .decimalType("price", 125000.0)
                .integerType("stock", 100);

        return builder
                .given("product exists", params)
                .uponReceiving("should get the product by id from repo")
                .path("/products/1")
                .method("GET")
                .willRespondWith()
                .headers(Map.of("Content-Type", "application/json"))
                .status(200)
                .body(productBody)
                .toPact(V4Pact.class);
    }

    @Test
    @PactTestFor(providerName = "ProviderTeam")
    public void testStockRequest(MockServer mockServer) throws IOException {
        OrderRepository repository = Mockito.mock(OrderRepository.class);

        OrderServiceImpl underTest = new OrderServiceImpl(repository);
        underTest.setBaseUrl(mockServer.getUrl() + "/products");

        var request = new CreateOrderRequest();
        var item = new CreateOrderRequestLinesInner();
        item.setQuantity(2);
        var productRef = new CreateOrderRequestLinesInnerProduct();
        productRef.setId("1");
        item.setProduct(productRef);
        var lines = List.of(item);
        request.setLines(lines);

        CreateOrderResponse resp = underTest.createOrder(request);
        for (CreateOrderResponseLinesInner line : resp.getLines()) {
            final CreateOrderResponseLinesInnerProduct product = line.getProduct();
            Assertions.assertThat(product).isNotNull();
            if (product != null) {
                Assertions.assertThat(product.getVendor()).isEqualTo("AstroForge");
                Assertions.assertThat(product.getName()).isEqualTo("Quantum Stabilizer Core");
            }
        }
    }
}
