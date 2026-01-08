package com.example.testing.CustomerRepository;

import com.example.testing.CustomerEntity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Integer> {
	  Customer findByEmail(String paramString);
	}