package com.hh.ecommerce.product.model;

import java.math.BigDecimal;

public record CreateProductCommand(
        String code,
        String name,
        String description,
        String image,
        String category,
        BigDecimal price, 
        int quantity) {

}
