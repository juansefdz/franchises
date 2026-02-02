package com.franchies.proyect.domain.model.products.Gateway;
import com.franchies.proyect.domain.model.products.ProductEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface ProductGateway {
    
    public ProductEntity save(ProductEntity product);
    public Optional<ProductEntity> findById(UUID id);
    public List<ProductEntity> findAll();
    public void delete(UUID id);
    
}
