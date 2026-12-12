package com.ecom.product_service.controller;

import com.ecom.product_service.config.MapperConfig;
import com.ecom.product_service.dtos.ProductDtos;
import com.ecom.product_service.model.Product;
import com.ecom.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/products")
public class ProductController
{
  private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    public ResponseEntity<ProductDtos> createProduct(@RequestBody ProductDtos productDtos){

       ProductDtos productDtoss = productService.createProduct(productDtos);
       return new ResponseEntity<>(productDtoss, HttpStatus.CREATED);
    }
    @PostMapping("/saveProductwithCOmment")
    public ResponseEntity<Product> saveProductWithComment(@RequestBody Product product){

        Product products = productService.saveProductWithComment(product);
        return new ResponseEntity<>(products, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDtos>  getProductById(@PathVariable Long id){

        ProductDtos productDtoss = productService.getProductById(id);
        return ResponseEntity.ok(productDtoss);
    }

    @GetMapping("/queryMethod")
    public ResponseEntity<ProductDtos>  getProductByName(@RequestParam String productName)
    {
        ProductDtos productDtoss = productService.getProductByName(productName);
        return ResponseEntity.ok(productDtoss);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<ProductDtos>>  getProducts(){

        List<ProductDtos> productDtoss = productService.getAllProducts();
        return ResponseEntity.ok(productDtoss);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDtos> createProduct(@PathVariable Long id,
                                                     @RequestBody ProductDtos productDtos)
    {
        ProductDtos productDtoss = productService.updateProduct(id, productDtos);
        return ResponseEntity.status(HttpStatus.CREATED).body(productDtos);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductDtos> UpdatePartialProduct(@PathVariable Long id,
                                                            @RequestBody Map<String, Object> map)
    {
       ProductDtos productDtos = productService.UpdatePartialProduct(id, map);
        return ResponseEntity.status(HttpStatus.OK).body(productDtos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> DeleteById(@PathVariable Long id)
    {
       productService.deletebyId(id);
       return ResponseEntity.ok("Deleted succefully");
    }

    @GetMapping("/paging")
    public Iterable<Product> getProductsByPaging(
            @RequestParam int page,
            @RequestParam int size)
    {
       return productService.getProductsWithPaging(page, size);
    }

    @GetMapping("/getproducts/{price}")
    public ResponseEntity<List<ProductDtos>>  getProductsByPriceSortAsc(@PathVariable double price)
    {
        List<ProductDtos> productDtoss = productService.getByPriceSorted(price);
        return ResponseEntity.ok(productDtoss);
    }

}
