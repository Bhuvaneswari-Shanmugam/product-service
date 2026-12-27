
package com.shopsphere.product_service.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductResponse {

    private Long id;
    private String name;
    private Integer stockQuantity;
    private String description;
    private BigDecimal price;
    private String category;
}
