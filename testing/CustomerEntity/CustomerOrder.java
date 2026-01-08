package com.example.testing.CustomerEntity;

import com.example.testing.CustomerEntity.Customer;
import com.example.testing.entity.AdminImage;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class CustomerOrder {

	 @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private int customerorderid;
	  
	  private String name;
	  
	  private String email;
	  
	  private String status;
	  
	  private int price;
	  
	  private int quantity;
	  
	  @ManyToOne
	  private Customer customer;
	  
	  @ManyToOne
	  private AdminImage adminImage;
	  
	  public int getPrice() {
	    return this.price;
	  }
	  
	  public void setPrice(int price) {
	    this.price = price;
	  }
	  
	  public String getStatus() {
	    return this.status;
	  }
	  
	  public void setStatus(String status) {
	    this.status = status;
	  }
	  
	  public int getCustomerorderid() {
	    return this.customerorderid;
	  }
	  
	  public void setCustomerorderid(int customerorderid) {
	    this.customerorderid = customerorderid;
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
	  
	  public Customer getCustomer() {
	    return this.customer;
	  }
	  
	  public void setCustomer(Customer customer) {
	    this.customer = customer;
	  }
	  
	  public AdminImage getAdminImage() {
	    return this.adminImage;
	  }
	  
	  public void setAdminImage(AdminImage adminImage) {
	    this.adminImage = adminImage;
	  }
	  
	  public int getQuantity() {
	    return this.quantity;
	  }
	  
	  public void setQuantity(int quantity) {
	    this.quantity = quantity;
	  }
	  
	  public String toString() {
	    return "CustomerOrder [customerorderid=" + this.customerorderid + ", name=" + this.name + ", email=" + this.email + ", status=" + this.status + ", price=" + this.price + ", quantity=" + this.quantity + ", customer=" + this.customer + ", adminImage=" + this.adminImage + "]";
	  }
}
