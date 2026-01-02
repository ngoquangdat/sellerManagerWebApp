package com.example.sellermanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sellermanager.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
	boolean existsByExternalId(Long externalId);
	List<Product> findByTitleStartingWithIgnoreCase(String keyword);
}

