package com.ecom.product_service.service;

import com.ecom.product_service.config.MapperConfig;
import com.ecom.product_service.dtos.ProductDtos;
import com.ecom.product_service.exception.ProductNotFoundException;
import com.ecom.product_service.mapper.Mapper;
import com.ecom.product_service.model.Comment;
import com.ecom.product_service.model.Order;
import com.ecom.product_service.model.Product;
import com.ecom.product_service.repository.ProductPagingAndSortingRepo;
import com.ecom.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductService
{
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final ProductPagingAndSortingRepo productPagingAndSortingRepo;

    public ProductDtos createProduct(ProductDtos productDtos)
    {
          Mapper mapper = new Mapper();
          Product product = mapper.toModel(productDtos);
//         Product product = modelMapper.map(productDtos, Product.class);
         boolean check = checkProductNameIsAvailable(productDtos.getProductName());
         if(check)
         {
             Product result = productRepository.save(product);
             return  mapper.toDtos(product);//modelMapper.map(result, ProductDtos.class);
         }
         else
             throw new RuntimeException("Product Name is not available");
    }

    private boolean checkProductNameIsAvailable(String pname)
    {
        return pname!=null && !pname.isEmpty();
    }

    //contains 2 Comment and Order
    public Product saveProductWithComment(Product product)
    {
      Comment comment = product.getComment();

      List<Order> orders = product.getOrder();

      if(comment != null)
        comment.setProduct(product);

      if(orders != null)
      {
          for (Order order : orders)
          {
              order.setProducts(product);
          }
      }

      return productRepository.save(product);
    }

    public ProductDtos getProductById(Long productId)
    {
       Product product = productRepository.findById(productId).
               orElseThrow(() -> new ProductNotFoundException("Product not found with id : {}" + productId));
       return Mapper.toDtos(product);
    }

    public ProductDtos updateProduct(Long id, ProductDtos productDtos)
    {
        Product products = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id {}:" + id));

//        Product prod = Mapper.toModel(productDtos); //insted on manually writting the mapper class,
        // you can add modelMapper dependency
        modelMapper.map(productDtos, products);
        Product resultProduct = productRepository.save(products);

        return modelMapper.map(products, ProductDtos.class);
    }

    //also by using reflection we can do this
    public ProductDtos UpdatePartialProduct(Long id, Map<String, Object> updates)
    {
        Product product = productRepository.findById(id).orElseThrow(() ->
                new ProductNotFoundException("Product Not Found With Id {}:"+ id));

        updates.forEach((key, value)-> {
            switch (key) {
                case "productName":
                    product.setProductName((String) value);
                    break;
                case "price":
                    product.setPrice((Double) value);
                    break;
                case "availableStock":
                    product.setAvailableStock((Integer) value);
                    break;
                default:
                    throw new ProductNotFoundException("field is not supported...!");
            }
        });
        Product result =productRepository.save(product);
        return modelMapper.map(result, ProductDtos.class);
    }

    public List<ProductDtos> getAllProducts()
    {
       List<Product> products = productRepository.findAll();
       List<ProductDtos> prods = products
               .stream()
               .map(product -> modelMapper.map(product, ProductDtos.class))
               .collect(Collectors.toList()) ;
       return prods;
    }

    public void deletebyId(Long id)
    {
        productRepository.deleteById(id);
    }

    public Iterable<Product> getProductsWithPaging(int page, int size)
    {
       return productPagingAndSortingRepo.findAll(PageRequest.of(page, size));
    }

    public ProductDtos getProductByName(String pname)
    {
//        Product product = productRepository.findByProductName(pname);
        Product product = productRepository.findByProductNames(pname);
        System.out.println(product);
        return modelMapper.map(product, ProductDtos.class);
    }

    public List<ProductDtos> getByPriceSorted(double price)
    {
        List<Product> products = productRepository.findByPriceOrderByProductNameAsc(price);
        return products
                     .stream()
                     .map(product -> modelMapper.map(product, ProductDtos.class))
                     .collect(Collectors.toList());
    }


}
