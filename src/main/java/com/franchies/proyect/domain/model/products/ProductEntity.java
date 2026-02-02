package com.franchies.proyect.domain.model.products;

import java.time.Instant;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder (toBuilder = true)
public class ProductEntity {
    
    private UUID id;
    private String name;
    private String description;
    private double price;
    private int stock;
    private String category;
    private Instant createdAt;
    private Instant updatedAt;
}
