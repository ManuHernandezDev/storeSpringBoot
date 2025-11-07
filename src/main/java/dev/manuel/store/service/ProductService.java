package dev.manuel.store.service;

import java.util.List;

import dev.manuel.store.dto.ProductRequest;
import dev.manuel.store.dto.ProductResponse;

public interface ProductService {
    ProductResponse save(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    ProductResponse findById(Long id);

    List<ProductResponse> findAll();

    void deleteById(Long id);
}
