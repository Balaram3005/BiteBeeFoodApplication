package com.cg.BiteBeeFoodApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.BiteBeeFoodApplication.entity.Admin;

@Repository
public interface adminRepository extends JpaRepository<Admin, Integer> {

    Admin findByAdminEmail(String adminEmail);
}
