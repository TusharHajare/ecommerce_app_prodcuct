package com.ecom.product_service.service;

import com.ecom.product_service.dtos.ProductDtos;
import com.ecom.product_service.mapper.Mapper;
import com.ecom.product_service.model.Product;
import com.ecom.product_service.repository.ProductRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest
{
    @Mock
    ProductRepository productRepository;

    @Mock
    ModelMapper modelMapper;

    @InjectMocks
    ProductService productService;

//    private static ProductDtos productDtos = null;

    @BeforeAll
    public static void executeBeforeAll()
    {
        System.out.println("beforeall");
    }

    @BeforeEach
    public void executeBeforeEach() {
        System.out.println("before Each");
    }

  @Test
  public void createProductShouldSaveProduct()
  {
      // Arrange
      ProductDtos productDtos = new ProductDtos();
      productDtos.setId(1L);
      productDtos.setProductName("Iphone");
      productDtos.setPrice(120000);
      productDtos.setAvailableStock(300);

      Product products = modelMapper.map(productDtos, Product.class);

      Mockito.when(productRepository.save(Mockito.any(Product.class)))
              .thenReturn(products);

      // Act
      ProductDtos expectedResult = productService.createProduct(productDtos);

      // Assert
      Assertions.assertNotNull(expectedResult);

      Assertions.assertEquals("Iphone", expectedResult.getProductName());

      Mockito.verify(productRepository, Mockito.times(1))
              .save(Mockito.any(Product.class));

    //      Important concepts to understand
    //      Method	           Purpose
    //      @Test ->	Identifies a test method.
    //      when().thenReturn()	->  Defines mock behavior.
//          Mockito.any()	Matches any object of the specified type.
//          assertNotNull()	Checks that the result is not null.
//          assertEquals()	Compares expected and actual values.
//          verify()	Checks whether a mock method was called.
//          times(1)	Checks that the method was called exactly once.
  }

  //Check this exception comes as mention in product service if productname is not mention.
    @Test
    public void testException_ifNoProductNameIncreateProductShouldSaveProduct() {
        // Arrange

//        productDtos.setProductName("");
        ProductDtos productDtos = new ProductDtos();
        productDtos.setId(1L);
        productDtos.setProductName("");
        productDtos.setPrice(120000);
        productDtos.setAvailableStock(300);

        RuntimeException runtimeException = Assertions.assertThrows(RuntimeException.class, () ->
                productService.createProduct(productDtos));

        Assertions.assertEquals("Product Name is not available", runtimeException.getMessage());

    }


  @Test
  public void getProductShouldGetProductByName()
  {
      ProductDtos productDtos = new ProductDtos();
      productDtos.setProductName("Macbook");
      productDtos.setPrice(8900000);
      productDtos.setAvailableStock(5);

      Product product = new Product();
      product.setProductName("Macbook");
      product.setPrice(8900000);
      product.setAvailableStock(5);

      Mockito.when(productRepository.findByProductNames(productDtos.getProductName()))
              .thenReturn(product);

      Mockito.when(modelMapper.map(product, ProductDtos.class)).thenReturn(productDtos);

      ProductDtos expResult = productService.getProductByName("Macbook");

      Assertions.assertNotNull(expResult);

//      Assertions.assertEquals(productDtos.getProductName(), expResult.getProductName());

      Mockito.verify(productRepository, Mockito.times(1))
              .findByProductNames("Macbook");
     }

     @Test
     public void deleteByIdShouldDeleteProductsuccessfully()
     {
       Mockito.doNothing().when(productRepository).deleteById(1l); //Recorded
       productService.deletebyId(1l);
       Mockito.verify(productRepository, Mockito.times(1)).deleteById(1l);
     //This asks the mock, "Was deleteById called exactly once with the argument 1?"
     }

     //Test the private method
    @Test
    public void testPrivateMethod_validateProductName() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
       Method validateProductName = ProductService.class.getDeclaredMethod("checkProductNameIsAvailable", String.class);
       validateProductName.setAccessible(true);
//     This turns off Java's access check for this Method object. The method itself stays private.
       Boolean productname = (Boolean) validateProductName.invoke(productService, "");
        Assertions.assertFalse(productname);
    }


    @AfterAll
    public static void executeAfterAll() {
        System.out.println("After all");
    }

    @AfterEach
    public void executeAfterEach() {
        System.out.println("After Each");
    }

}