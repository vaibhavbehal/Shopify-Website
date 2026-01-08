package com.example.testing.CustomerEntity;

import com.example.testing.CustomerEntity.CartTable;
import com.example.testing.CustomerEntity.CustomerOrder;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Customer {

	 @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private int customerid;
	  
	  private String name;
	  
	  private String email;
	  
	  private String password;
	  
	  @OneToMany(mappedBy = "customer", cascade = {CascadeType.ALL}, fetch = FetchType.EAGER)
	  private List<CustomerOrder> customerOrder = new ArrayList<>();
	  
	  @OneToMany(mappedBy = "customer", cascade = {CascadeType.ALL}, fetch = FetchType.EAGER)
	  private List<CartTable> customerCartTable = new ArrayList<>();
	  
	  public List<CartTable> getCustomerCartTable() {
	    return this.customerCartTable;
	  }
	  
	  public void setCustomerCartTable(List<CartTable> customerCartTable) {
	    this.customerCartTable = customerCartTable;
	  }
	  
	  public List<CustomerOrder> getCustomerOrder() {
	    return this.customerOrder;
	  }
	  
	  public void setCustomerOrder(List<CustomerOrder> customerOrder) {
	    this.customerOrder = customerOrder;
	  }
	  
	  public int getCustomerid() {
	    return this.customerid;
	  }
	  
	  public void setCustomerid(int customerid) {
	    this.customerid = customerid;
	  }
	  
	  public String getName() {
	    return this.name;
	  }
	  
	  public void setName(String name) {
	    this.name = name;
	  }
	  
	  public String getEmail() {
	    return this.email;
	  }
	  
	  public void setEmail(String email) {
	    this.email = email;
	  }
	  
	  public String getPassword() {
	    return this.password;
	  }
	  
	  public void setPassword(String password) {
	    this.password = password;
	  }
	  
	  public String toString() {
	    return "Customer [customerid=" + this.customerid + ", name=" + this.name + ", email=" + this.email + ", password=" + this.password + ", customerOrder=" + this.customerOrder + ", customerCartTable=" + this.customerCartTable + "]";
	  }
}
