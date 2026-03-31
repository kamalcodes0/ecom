package com.kd.ecom.services.implementations;

import com.kd.ecom.domain.Product;
import com.kd.ecom.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public List<Product> getAllProducts (){
        return productRepository.findAll();
    }
}
