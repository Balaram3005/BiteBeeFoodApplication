package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.Products;
import com.cg.BiteBeeFoodApplication.repository.productsRepository;

@Service
public class ProductsServices {
	@Autowired
	productsRepository repo;
	//1.Add products
	public void addProduct(Products p) {
		repo.save(p);
	}
	//2.get all products
	public List<Products> getAllProducts(){
		List<Products> list=repo.findAll();
		return list;
	}
	//3. get product
	public Products getProduct(int id) {
		Products p=repo.findById(id).get();
		return p;
	}
	//4.delete product
	public void deleteProduct(int id) {
		repo.deleteById(id);
	}
	//5.update product
	public void updateProduct(int id,Products product) {
		Products ps=repo.findById(id).get();
		ps.setPname(product.getPname());
		ps.setPprice(product.getPprice());
		ps.setPdescription(product.getPdescription());
		repo.save(ps);
	}
	//6.get product by email
	public Products getProductByEmail(String name) {
		Products p=repo.findByPname(name);
		if(p!=null) {
			return p;
		}
		return null;
		
	}

}
