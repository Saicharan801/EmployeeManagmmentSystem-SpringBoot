package com.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Product;
import com.exception.ProductNotFoundException;
import com.repositry.ProductRepositry;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductService {

	@Autowired
	private ProductRepositry repo;
	
	public Product saveProduct(Product product) {
		return repo.save(product);
	}
	
	public Product UpdateProduct(Product product) {
		return repo.save(product);
	}
	
	public void deleteProduct(Long id) {
		repo.deleteById(id);
	}
	
	public Product GetProduct(Long id) throws Exception {
		Optional<Product> product=repo.findById(id);
		if(product.isPresent()) {
			return product.get();
		}
		log.debug("product not fount");
		throw new ProductNotFoundException("product not found");
	}
	
	public List<Product> getAllProducts(){
		return repo.findAll();
	}
	
}
