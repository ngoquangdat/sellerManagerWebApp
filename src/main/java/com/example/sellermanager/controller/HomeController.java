package com.example.sellermanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.sellermanager.entity.Product;
import com.example.sellermanager.repository.ProductRepository;

@Controller
public class HomeController {
	  @GetMapping("/home")
	    public String home(Model model) {
	        model.addAttribute("products", productRepository.findAll());
	        return "home";
	    }
	@Autowired
    private ProductRepository productRepository;
	 @GetMapping("/home/search")
	    public String search(
	            @RequestParam("keyword") String keyword,
	            Model model) {

	        List<Product> products;

	        if (keyword == null || keyword.isBlank()) {
	            products = productRepository.findAll();
	        } else {
	            products = productRepository
	                    .findByTitleStartingWithIgnoreCase(keyword);
	        }

	        System.out.println("🔥 Search prefix = " + keyword);
	        System.out.println("🔥 Result = " + products.size());

	        model.addAttribute("products", products);

	        return "home";
	    }
	}

