package com.example.testing.entity;

import com.example.testing.CustomerEntity.CartTable;
import com.example.testing.CustomerEntity.CustomerOrder;
import com.example.testing.entity.Admin;
import com.example.testing.entity.NewAdminImage;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class AdminImage {

	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private int aId;
	  
	  private String image;
	  
	  private String video;
	  
	  private String name;
	  
	  private int price;
	  
	  private int stock;
	  
	  private int tax;
	  
	  private String brand;
	  
	  @JsonIgnore
	  @ManyToOne
	  private Admin admin;
	  
	  public String getVideo() {
	    return this.video;
	  }
	  
	  public void setVideo(String video) {
	    this.video = video;
	  }
	  
	  public String getName() {
	    return this.name;
	  }
	  
	  public void setName(String name) {
	    this.name = name;
	  }
	  
	  public String getBrand() {
	    return this.brand;
	  }
	  
	  public void setBrand(String brand) {
	    this.brand = brand;
	  }
	  
	  public int getPrice() {
	    return this.price;
	  }
	  
	  public int getTax() {
	    return this.tax;
	  }
	  
	  public void setTax(int tax) {
	    this.tax = tax;
	  }
	  
	  public void setPrice(int price) {
	    this.price = price;
	  }
	  
	  public int getStock() {
	    return this.stock;
	  }
	  
	  public void setStock(int stock) {
	    this.stock = stock;
	  }
	  @JsonIgnore
	  @OneToMany(mappedBy = "adminImage", cascade = {CascadeType.ALL}, fetch = FetchType.EAGER)
	  private List<NewAdminImage> newAdminImage = new ArrayList<>();
	  
	  @JsonIgnore
	  @OneToMany(mappedBy = "adminImage", cascade = {CascadeType.ALL}, fetch = FetchType.EAGER)
	  private List<CartTable> cartTable = new ArrayList<>();
	  
	  @JsonIgnore
	  @OneToMany(mappedBy = "adminImage", cascade = {CascadeType.ALL}, fetch = FetchType.EAGER)
	  private List<CustomerOrder> customerOrder = new ArrayList<>();
	  
	  public List<CustomerOrder> getCustomerOrder() {
	    return this.customerOrder;
	  }
	  
	  public void setCustomerOrder(List<CustomerOrder> customerOrder) {
	    this.customerOrder = customerOrder;
	  }
	  
	  public List<CartTable> getCartTable() {
	    return this.cartTable;
	  }
	  
	  public void setCartTable(List<CartTable> cartTable) {
	    this.cartTable = cartTable;
	  }
	  
	  public int getaId() {
	    return this.aId;
	  }
	  
	  public List<NewAdminImage> getNewAdminImage() {
	    return this.newAdminImage;
	  }
	  
	  public void setNewAdminImage(List<NewAdminImage> newAdminImage) {
	    this.newAdminImage = newAdminImage;
	  }
	  
	  public void setaId(int aId) {
	    this.aId = aId;
	  }
	  
	  public String getImage() {
	    return this.image;
	  }
	  
	  public void setImage(String image) {
	    this.image = image;
	  }
	  
	  public Admin getAdmin() {
	    return this.admin;
	  }
	  
	  public void setAdmin(Admin admin) {
	    this.admin = admin;
	  }
	  
	  public String toString() {
	    return "AdminImage [aId=" + this.aId + ", image=" + this.image + ", video=" + this.video + ", name=" + this.name + ", price=" + this.price + ", stock=" + this.stock + ", tax=" + this.tax + ", brand=" + this.brand + ", admin=" + this.admin + ", newAdminImage=" + this.newAdminImage + ", cartTable=" + this.cartTable + ", customerOrder=" + this.customerOrder + "]";
	  }
}
