package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.Admin;
import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.repository.adminRepository;

@Service
public class AdminServices {
	@Autowired
	adminRepository repo;
	//1 add admin
	public void addAdmin(Admin admin) {
		repo.save(admin);
	}
	public void delete(int id) {
		repo.deleteById(id);
	}
	public List<Admin> getAll(){
		List<Admin> list=repo.findAll();
		return list;
	}
	public Admin getAdmin(int id) {
	    return repo.findById(id).orElse(null);
	}

	public void update(Admin admin,int id) {
		Admin a=repo.findById(id).get();
		a.setAdminName(admin.getAdminName());
		a.setAdminEmail(admin.getAdminEmail());
		a.setAdminPassword(admin.getAdminPassword());
		repo.save(a);
	}
	public Admin findAdminEmail(String email) {
		return repo.findByAdminEmail(email);
	}
	public boolean validateLogicCredentials(String email,String password) {
		if(email==null || password==null) {
			return false;
		}
		email=email.trim();
		password=password.trim();
		Admin admin=repo.findByAdminEmail(email);
		if(admin==null) {
			return false;
		}
		return admin.getAdminPassword().equals(password);
		
	}

}
