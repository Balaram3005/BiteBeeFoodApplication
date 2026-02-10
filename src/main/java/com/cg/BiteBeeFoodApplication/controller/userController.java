package com.cg.BiteBeeFoodApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.service.UserServices;
@Controller
public class userController {
	@Autowired
	UserServices service;
	//1. FOr getting add User page
	@GetMapping("/addUser")
	public String addUserPage(Model model) {
		model.addAttribute("user",new User());
		return "Add_User";
	}
	//2. save user
	@PostMapping("/addingUser")
	public String addUser(@ModelAttribute User user) {
		service.addUser(user);
		return "redirect:/admin/services";
	}
	//3.update UserPage
	@GetMapping("updateUser/{id}")
	public String updateUserPage(@PathVariable int id,Model model) {
		User user=service.getUser(id);
		model.addAttribute("user",user);
		return "Update_User";
	}
	//4.Update user
	@PostMapping("/updatingUser/{id}")
	public String updateUser(@PathVariable int id,@ModelAttribute User user) {
		service.updateUser(id, user);
		return "redirect:/admin/services";
	}
	//5.delete user
	@GetMapping("/deleteUser/{id}")
	public String deleteUser(@PathVariable int id) {
		service.deleteUser(id);
		return "redirect:/admin/services";
	}
	//6. REGISTER PAGE (PUBLIC)
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }
    //7.save registred user
    @PostMapping("/saveUser")
    public String saveRegistredUser(@ModelAttribute User user,Model model) {
    	//optional:prevent duplicate email
    	if(service.existsUserByEmail(user.getUemail())) {
    		model.addAttribute("error","Email already exists");
    		model.addAttribute("User",user);
    		return "register";
    	}
    	service.addUser(user);
    	return "redirect:/Login";
    }
	
	
	
	
	
	
	
	
	
	
	
}
