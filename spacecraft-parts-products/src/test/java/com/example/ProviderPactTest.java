package com.example;

import static org.mockito.ArgumentMatchers.anyString;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestTemplate;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.example.generated.model.Product;
import com.example.repository.ProductRepository;

import au.com.dius.pact.core.model.annotations.PactDirectory;
import au.com.dius.pact.provider.junit5.HttpTestTarget;
import au.com.dius.pact.provider.junit5.PactVerificationContext;
import au.com.dius.pact.provider.junit5.PactVerificationInvocationContextProvider;
import au.com.dius.pact.provider.junitsupport.Provider;
import au.com.dius.pact.provider.junitsupport.State;
import au.com.dius.pact.provider.junitsupport.loader.PactFolder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@Provider("ProviderTeam")
@PactFolder("target/pacts")
@PactDirectory("pacts")
// @PactBroker(url = "http://localhost:8080")
public class ProviderPactTest {

    @MockitoBean
    ProductRepository repository;

    @BeforeEach
    void before(PactVerificationContext context) {
        context.setTarget(new HttpTestTarget("localhost", 8080));
    }

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void verifyPact(PactVerificationContext context) {
        context.verifyInteraction();
    }

    @State("product exists")
    public void toStockAvailableReadState() {
        log.info("Provider state 'product exists' performed.");
        Mockito.when(repository.getById(anyString()))
                .thenReturn(new Product().id("1").name("AstroForge - Quantum Stabilizer Core")
                        .description("Advanced quantum stabilization unit for FTL drives").price(125000.00).stock(8));
    }
}
