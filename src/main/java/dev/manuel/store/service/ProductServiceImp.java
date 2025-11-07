package dev.manuel.store.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import dev.manuel.store.dto.ProductRequest;
import dev.manuel.store.dto.ProductResponse;
import dev.manuel.store.excepcions.ProductNotFoundException;
import dev.manuel.store.mapper.ProductMapper;
import dev.manuel.store.model.Product;
import dev.manuel.store.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponse save(ProductRequest request) {
        Product product = new Product();
        product.setDescription(request.getDescription());
        product.setName(request.getName());
        product.setPrice(request.getPrice());

        return productMapper.toResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with Id " + id + " not found"));

        product.setDescription(request.getDescription());
        product.setName(request.getName());
        product.setPrice(request.getPrice());

        return productMapper.toResponse((productRepository.save(product)));
    }

    @Override
    public ProductResponse findById(Long id) {
        return productRepository.findById(id)
                .map(productMapper::toResponse)
                .orElseThrow(() -> new ProductNotFoundException("Product with Id " + id + " not found"));
    }

    @Override
    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        if (productRepository.findById(id).isEmpty())
            throw new ProductNotFoundException("Product with Id " + id + " not found");

        productRepository.deleteById(id);
    }

}
