package com.example.testing.Adminservice;


import com.example.testing.Adminservice.AdminserviceImpl;
import com.example.testing.entity.Admin;
import com.example.testing.repo.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Adminservice implements AdminserviceImpl {
	  @Autowired
	  private AdminRepo adminRepo;
	  
	  public Admin loginAdmin(String email, String password) {
	    Admin validAdmin = this.adminRepo.findByEmail(email);
	    if (validAdmin != null && validAdmin.getPassword().equals(password))
	      return validAdmin; 
	    return null;
	  }
	}
