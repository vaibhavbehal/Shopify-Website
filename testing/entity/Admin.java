package com.example.testing.entity;

import jakarta.persistence.Entity;
import com.example.testing.entity.AdminImage;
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
public class Admin {

	 @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private int id;
	  
	  private String name;
	  
	  private String password;
	  
	  private String email;
	  
	  private String image;
	  
	  @OneToMany(mappedBy = "admin", cascade = {CascadeType.ALL}, fetch = FetchType.EAGER)
	  private List<AdminImage> adminImage = new ArrayList<>();
	  
	  public int getId() {
	    return this.id;
	  }
	  
	  public List<AdminImage> getAdminImage() {
	    return this.adminImage;
	  }
	  
	  public void setAdminImage(List<AdminImage> adminImage) {
	    this.adminImage = adminImage;
	  }
	  
	  public void setId(int id) {
	    this.id = id;
	  }
	  
	  public String getName() {
	    return this.name;
	  }
	  
	  public void setName(String name) {
	    this.name = name;
	  }
	  
	  public String getPassword() {
	    return this.password;
	  }
	  
	  public void setPassword(String password) {
	    this.password = password;
	  }
	  
	  public String getEmail() {
	    return this.email;
	  }
	  
	  public void setEmail(String email) {
	    this.email = email;
	  }
	  
	  public String getImage() {
	    return this.image;
	  }
	  
	  public void setImage(String image) {
	    this.image = image;
	  }
	  
	  public String toString() {
	    return "Admin [id=" + this.id + ", name=" + this.name + ", password=" + this.password + ", email=" + this.email + ", image=" + this.image + ", adminImage=" + this.adminImage + "]";
	  }
}
