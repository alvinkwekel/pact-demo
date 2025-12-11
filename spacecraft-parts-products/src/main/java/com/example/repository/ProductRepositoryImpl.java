package com.example.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.example.generated.model.Product;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

        private static final Map<String, Product> products = new HashMap<>();

        static {
                products.put("1", new Product().id("1").name("AstroForge - Quantum Stabilizer Core")
                                .description("Advanced quantum stabilization unit for FTL drives").price(125000.00)
                                .stock(8));
                products.put("2", new Product().id("2").name("NebulaCore - Plasma Conduit Assembly")
                                .description("High-efficiency plasma routing for propulsion systems").price(45500.00)
                                .stock(15));
                products.put("3", new Product().id("3").name("AstroForge - Neutron Shield Generator")
                                .description("Multi-layer defensive shielding matrix").price(89999.99).stock(12));
                products.put("4", new Product().id("4").name("NebulaCore - Hyperdrive Coupling")
                                .description("Dimensional rift coupling mechanism").price(275000.00).stock(3));
                products.put("5", new Product().id("5").name("VoidTech - Thermal Regulator Module")
                                .description("Advanced heat dissipation system").price(12500.00).stock(50));
        }

        @Override
        public Collection<Product> findAll() {
                return products.values();
        }

        @Override
        public Product getById(String id) {
                return products.get(id);
        }
}
