package com.ecom.product_service.repository;

import com.ecom.product_service.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>
{
   //Query Method
    Product findByProductName(String productName);

   //sort the data by Asc Order
   List<Product> findByPriceOrderByProductNameAsc(double price);

   //sql query - partial update
   @Query("SELECT p FROM Product p where p.productName LIKE %:productName%")
   Product findByProductNames(String productName);


}
