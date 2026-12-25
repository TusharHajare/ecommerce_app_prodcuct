package com.ecom.product_service.dtos;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDtos
{
        private Long id;
        private String productName;
        private double price;
        private int availableStock;
}


