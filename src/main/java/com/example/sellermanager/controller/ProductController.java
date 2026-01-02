package com.example.sellermanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.sellermanager.entity.Product;
import com.example.sellermanager.service.ProductService;

import org.springframework.ui.Model;


@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/import")
    public ResponseEntity<String> importProducts() {
        productService.importProducts();
        return ResponseEntity.ok("Import product thành công!");
    }
    @GetMapping
    public String list(
        @RequestParam(required = false) String keyword,
        Model model
    ) {
        model.addAttribute("products", productService.search(keyword));
        return "products";
    }
}

