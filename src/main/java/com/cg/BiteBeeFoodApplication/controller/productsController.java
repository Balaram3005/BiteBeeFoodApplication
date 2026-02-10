package com.cg.BiteBeeFoodApplication.controller;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.cg.BiteBeeFoodApplication.entity.Products;
import com.cg.BiteBeeFoodApplication.service.ProductsServices;

@Controller
public class productsController {
	@Autowired
	public ProductsServices service;
	//1.Add product page
	@GetMapping("/addProduct")
	public String addProductPage(Model model) {
		model.addAttribute("product",new Products());
		return "Add_Product";
	}
	//2.add product
	@PostMapping("/adminProduct")
	public String addProduct(@ModelAttribute Products product) {
		service.addProduct(product);
		return "redirect:/admin/services";
	}
	//3.update product page
	@GetMapping("/updateProduct/{productId}")
	public String updateProductPage(@PathVariable int productId,Model model) {
		Products product=service.getProduct(productId);
		model.addAttribute("product",product);
		return "Update_Product";
	}
	//4.update product
	 @PostMapping("/updatingProduct/{productId}")
	    public String updateProduct(
	            @PathVariable int productId,
	            @ModelAttribute Products product) {

	        service.updateProduct(productId, product);
	        return "redirect:/admin/services";
	  }
	 //5.Delete product
	 @GetMapping("deleteProduct/{productId}")
	 public String deleteProduct(@PathVariable int productId) {
		 service.deleteProduct(productId);
		 return "redirect:/admin/services";
	 }
	 
	

}
