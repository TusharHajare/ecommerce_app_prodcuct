package com.ecom.product_service.mapper;

import com.ecom.product_service.dtos.ProductDtos;
import com.ecom.product_service.model.Product;

public class Mapper
{

    public static Product toModel(ProductDtos productDtos)
    {
        Product product = new Product();
//        product.setProductId(productDtos.getProductId());
        product.setProductName(productDtos.getProductName());
        product.setPrice(productDtos.getPrice());
        product.setAvailableStock(productDtos.getAvailableStock());

        return product;
    }
  public static ProductDtos toDtos(Product product)
  {
      ProductDtos productDtos = new ProductDtos();
//      productDtos.setProductId(product.getProductId());
      productDtos.setProductName(product.getProductName());
      productDtos.setPrice(product.getPrice());
      productDtos.setAvailableStock(product.getAvailableStock());

      return productDtos;
  }
}
