package com.ecom.product_service.service;

import com.ecom.product_service.model.Customer;
import com.ecom.product_service.model.Product;
import com.ecom.product_service.repository.CustomerRepository;
import com.ecom.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CustomerService
{
   private final ProductRepository productRepository;

   private final CustomerRepository customerRepository;

   public Customer createCustomer(Customer customer)
   {
       return customerRepository.save(customer);
   }

   public Product addCustomerToProduct(Long pid, Long cid){
       Optional<Product> product = productRepository.findById(pid);
       Optional<Customer> customer = customerRepository.findById(cid);

       if(product.isPresent() && customer.isPresent()){
           product.get().getCustomers().add(customer.get());
            productRepository.save(product.get());
            return product.get();
       }
       else {
           throw new IllegalArgumentException("Product/Customer not found");
       }
   }

       public List<Customer> getAllCustomers()
       {
          return customerRepository.findAll();
       }

    public String deletedCustomer(Long cid)
    {
        customerRepository.deleteById(cid);
        return "Customer deleted sucessfully of id :" + cid;
    }
}

