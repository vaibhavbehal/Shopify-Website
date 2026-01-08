package com.example.testing.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.testing.entity.Admin;

@Repository
public interface AdminRepo extends JpaRepository<Admin, Integer> {
	  Admin findByEmail(String paramString);
	}
