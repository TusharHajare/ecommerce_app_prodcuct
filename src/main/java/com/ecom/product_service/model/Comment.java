package com.ecom.product_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Comment
{
   @Id
   @GeneratedValue(strategy = GenerationType.AUTO)
   private Long cid;

   private String comments;

   @OneToOne
   @JoinColumn(name = "product_id", nullable = false)
   @JsonIgnore  //if response goes infinite loop
   private Product product;

}
