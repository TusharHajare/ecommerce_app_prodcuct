package com.ecom.product_service.service;

import com.ecom.product_service.exception.ProductNotFoundException;
import com.ecom.product_service.model.Order;
import com.ecom.product_service.model.Product;
import com.ecom.product_service.repository.OrderRepository;
import com.ecom.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class OrderService {

 private final OrderRepository orderRepository;
 private final ProductRepository productRepository;

 public Order createOrder(Long productId, Order order)
 {
    Optional<Product> product = productRepository.findById(productId);

    if(product.isPresent())
    {
       Product product1 = product.get();
       order.setProducts(product1);
       return orderRepository.save(order);
    }
    else
        throw new ProductNotFoundException("Product not found with id : "+ productId);
 }
}
