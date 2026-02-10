package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.repository.userRepository;

@Service
public class UserServices {
	@Autowired
	userRepository repo;
	//1.Get all users
	public List<User> getAllUser(){
		List<User> list=repo.findAll();
		return list;
	}
	//2.Get the single user
	public User getUser(int id) {
		User u=repo.findById(id).get();
		return u;
	}
	//3. Find user by email
	public User getUserByEmail(String email) {
		User e=repo.findUserByUemail(email);
		return e;
	}
	//4. check email exists
	public boolean existsUserByEmail(String email) {
		return repo.existsUserByUemail(email);
		
	}
	//5.save user
	public void addUser(User u) {
		repo.save(u);
	}
	//6. updating user
	public void updateUser(int id,User u) {
		User user=repo.findById(id).get();
		user.setUname(u.getUname());
		user.setUemail(u.getUemail());
		user.setUpassword(u.getUpassword());
		user.setUnumber(u.getUnumber());
		user.setOrders(u.getOrders());
		repo.save(user);
	}
	//7. delete user
	public void deleteUser(int id) {
		User user=repo.findById(id).get();
		repo.delete(user);
	}
	//8.
	public boolean validateLogicCredentials(String email,String password) {
		if(email==null || password==null) {
			return false;
		}
		email=email.trim();
		password=password.trim();
		User user=repo.findUserByUemail(email);
		if(user==null) {
			return false;
		}
		return user.getUpassword().equals(password);
		
	}
}
