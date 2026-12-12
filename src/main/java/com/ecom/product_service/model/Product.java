package com.ecom.product_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product
{
   @Id
   @GeneratedValue(strategy = GenerationType.AUTO)
   private Long productId;

   private String productName;
   private double price;
   private int availableStock;

   @OneToOne(mappedBy = "product", cascade = CascadeType.ALL)
   private Comment comment;

   @OneToMany(mappedBy = "products", cascade = CascadeType.ALL)
   private List<Order> order;

   @ManyToMany
   @JoinTable(
           name = "Product_Customer",
           joinColumns = @JoinColumn(name = "Product_Id"),
           inverseJoinColumns = @JoinColumn(name = "Customer_Id")
   )
   private List<Customer> customers;

}
