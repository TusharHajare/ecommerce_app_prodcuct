package com.ecom.product_service.controller;

import com.ecom.product_service.model.Comment;
import com.ecom.product_service.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class CommentController
{
    private final CommentService commentService;

    @PostMapping("/{product_id}")
    public ResponseEntity<Comment> createComment(@PathVariable Long product_id, @RequestBody Comment comment)
    {
       return ResponseEntity.ok(commentService.addComment(product_id, comment));
    }
}
