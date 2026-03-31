package com.kd.ecom.controllers;

import com.kd.ecom.domain.Product;
import com.kd.ecom.services.implementations.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {this.productService = productService; }

    @GetMapping
    public List<Product> getAllProducts (){

        return productService.getAllProducts();
    }


}
