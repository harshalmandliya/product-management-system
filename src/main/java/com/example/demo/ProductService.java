package com.example.demo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
@Service
public class ProductService {
	@Autowired
ProductDB p;
	public List<Product> getAllProducts(){
		return p.findAll();
	}
	
	public Product getProduct(String name) {
		return p.findByName(name);
	}
}
