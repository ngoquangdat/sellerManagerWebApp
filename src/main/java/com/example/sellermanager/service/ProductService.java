package com.example.sellermanager.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.sellermanager.dto.ProductApiDto;
import com.example.sellermanager.entity.Product;
import com.example.sellermanager.repository.ProductRepository;


@Service
public class ProductService {

    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private ProductRepository productRepository;
    
    
    public String url = "https://fakestoreapi.com/products";

//    public List<Product> getProductsFromApi() {
//        ResponseEntity<Product[]> response =
//                restTemplate.getForEntity(url, Product[].class);
//
//        return Arrays.asList(response.getBody());
//    }
    public List<Product> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return productRepository.findAll();
        }
        return productRepository.findByTitleStartingWithIgnoreCase(keyword);
    }
    public void importProducts() {
        ProductApiDto[] dtos =
                restTemplate.getForObject(url, ProductApiDto[].class);

        if (dtos == null) return;

        for (ProductApiDto dto : dtos) {

            // ✅ kiểm tra theo externalId
            if (productRepository.existsById(dto.getId())) {
                continue;
            }

            Product product = new Product();
            product.setExternalId(dto.getId());
            product.setTitle(dto.getTitle());
            product.setPrice(dto.getPrice());

            // ❗ KHÔNG SET ID
            productRepository.save(product);
        }
    }
}

