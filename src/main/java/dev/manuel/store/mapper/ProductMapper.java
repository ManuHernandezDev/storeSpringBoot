package dev.manuel.store.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import dev.manuel.store.dto.ProductRequest;
import dev.manuel.store.dto.ProductResponse;
import dev.manuel.store.model.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse toResponse(Product product);

    @Mapping(target = "id", ignore = true) // <-- ignoramos id
    Product toEntity(ProductRequest dto);
}
