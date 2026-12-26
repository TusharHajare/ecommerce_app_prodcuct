package com.ecom.product_service.controller;

import com.ecom.product_service.model.Customer;
import com.ecom.product_service.model.Product;
import com.ecom.product_service.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/customer")
public class CustomerController
{
    private final CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer){
     Customer customer1 = customerService.createCustomer(customer);
    return ResponseEntity.ok(customer1);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Customer>> getAllCustomers()
    {
       return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @PostMapping("/add-customer-to-product")
    public ResponseEntity<Product> addCustomerToProduct(@RequestParam Long pid, @RequestParam Long cid)
    {
       return ResponseEntity.ok(customerService.addCustomerToProduct(pid, cid));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable("id") Long cid)
    {
         String str = customerService.deletedCustomer(cid);
      return ResponseEntity.ok(str);
    }


//    {
//        "productId": 1,
//            "productName": "Apple Mobile",
//            "price": 90000.0,
//            "availableStock": 2,
//            "comment": {
//        "cid": 1,
//                "comments": "its a brand good quality product"
//    },
//        "order": [
//        {
//            "id": 1,
//                "count": 34
//        }
//    ],
//        "customers": [
//        {
//            "cId": 1,
//                "name": "Tushar Hajare",
//                "address": "Kharadi Pune",
//                "email": "tushar123@gmail.com"
//        }
//    ]
//    }
}
