package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Product;
import com.service.ProductService;


@RestController
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@PostMapping("/saveProduct")
	public Product saveProd(@RequestBody Product product) {
		return service.saveProduct(product);
	}
	
	@PostMapping("/updateProduct")
	public Product updateProd(@RequestBody Product product) {
		return service.UpdateProduct(product);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteProduct(@PathVariable Long id) {
		service.deleteProduct(id);
	}
	
	@GetMapping("/getProduct/{id}")
	public Product GetProuct(@PathVariable Long id) throws Exception {
		return service.GetProduct(id);
	}
	
	@GetMapping("/getAllProducts")
	public List<Product> GetAllProuct() {
		return service.getAllProducts();
	}

}
