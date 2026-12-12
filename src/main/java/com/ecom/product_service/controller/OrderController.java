package com.ecom.product_service.controller;

import com.ecom.product_service.model.Order;
import com.ecom.product_service.repository.OrderRepository;
import com.ecom.product_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/orders")
public class OrderController
{
  private final OrderService orderService;

  @PostMapping("/{product_id}")
  public ResponseEntity<Order> createOrder(@PathVariable Long product_id,
                                           @RequestBody Order order)
  {
     return ResponseEntity.ok(orderService.createOrder(product_id, order));
  }

}
