package com.example.model;

import java.util.List;

import lombok.Data;

@Data
public class Order {
    private String id;
    private List<Line> lines;

    @Data
    public class Line {
        private ProductRef product;
    }

    @Data
    public class ProductRef {
        private String id;
    }
}
