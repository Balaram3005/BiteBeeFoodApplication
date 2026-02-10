package com.cg.BiteBeeFoodApplication.repository;

import java.net.Inet4Address;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.BiteBeeFoodApplication.entity.Products;
import com.cg.BiteBeeFoodApplication.entity.User;
@Repository
public interface productsRepository extends JpaRepository<Products, Integer>{
	
	public Products findByPname(String name);

}
