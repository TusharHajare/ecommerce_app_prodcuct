package com.ecom.product_service.service;

import com.ecom.product_service.exception.ProductNotFoundException;
import com.ecom.product_service.model.Comment;
import com.ecom.product_service.model.Product;
import com.ecom.product_service.repository.CommentRepo;
import com.ecom.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CommentService
{
    private final ProductRepository productRepository;
    private final CommentRepo commentRepo;

    public Comment addComment(Long productId, Comment comment)
    {
       Optional<Product> product = productRepository.findById(productId);
      if(product.isPresent())
       {
           Product product1 = product.get();
           comment.setProduct(product1);
           return commentRepo.save(comment);
       }
       else {
           throw new RuntimeException("product not found with id :"+ productId);
       }
    }
}
