package com.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Product;

public interface ProductRepositry extends JpaRepository<Product, Long>{
	
	

}
