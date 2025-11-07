package dev.manuel.store.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductRequest {
    private Long id;
    @NotEmpty(message = "The field name cannot be empty")
    private String name;
    private String description;

    @NotNull(message = "the field price cannot be empty")
    private BigDecimal price;
    private Integer stock;

}
