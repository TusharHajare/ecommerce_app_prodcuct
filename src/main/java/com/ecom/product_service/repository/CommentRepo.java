package com.ecom.product_service.repository;

import com.ecom.product_service.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepo extends JpaRepository<Comment, Long>
{
}
