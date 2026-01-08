package com.example.testing.CustomerService;


import com.example.testing.CustomerEntity.Customer;
import com.example.testing.CustomerRepository.CustomerRepo;
import com.example.testing.CustomerService.CustomerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServicesImpl implements CustomerServices {
	  @Autowired
	  private CustomerRepo customerRepo;
	  
	  public Customer loggedincustomer(String email, String password) {
	    Customer validcustomer = this.customerRepo.findByEmail(email);
	    if (validcustomer != null && validcustomer.getPassword().equals(password))
	      return validcustomer; 
	    return null;
	  }
	}