package com.example.testing.CustomerEntity;

import com.example.testing.CustomerEntity.Customer;
import com.example.testing.entity.AdminImage;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class CartTable {

	 @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private int caId;
	  
	  private String image;
	  
	  private String name;
	  
	  @ManyToOne
	  private AdminImage adminImage;
	  
	  @ManyToOne
	  private Customer customer;
	  
	  public String getName() {
	    return this.name;
	  }
	  
	  public void setName(String name) {
	    this.name = name;
	  }
	  
	  public int getCaId() {
	    return this.caId;
	  }
	  
	  public void setCaId(int caId) {
	    this.caId = caId;
	  }
	  
	  public String getImage() {
	    return this.image;
	  }
	  
	  public void setImage(String image) {
	    this.image = image;
	  }
	  
	  public AdminImage getAdminImage() {
	    return this.adminImage;
	  }
	  
	  public void setAdminImage(AdminImage adminImage) {
	    this.adminImage = adminImage;
	  }
	  
	  public Customer getCustomer() {
	    return this.customer;
	  }
	  
	  public void setCustomer(Customer customer) {
	    this.customer = customer;
	  }
	  
	  public String toString() {
	    return "CartTable [caId=" + this.caId + ", image=" + this.image + ", name=" + this.name + ", adminImage=" + this.adminImage + ", customer=" + this.customer + "]";
	  }
}
