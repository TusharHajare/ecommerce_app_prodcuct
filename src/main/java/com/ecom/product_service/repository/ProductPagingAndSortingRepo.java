package com.ecom.product_service.repository;

import com.ecom.product_service.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

//PagingAndSortingRepository
public interface ProductPagingAndSortingRepo extends PagingAndSortingRepository<Product, Long>
{

}
