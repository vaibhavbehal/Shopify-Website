package com.example.testing.entity;

import com.example.testing.entity.AdminImage;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class NewAdminImage {

	 @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private int anId;
	  
	  @ManyToOne
	  private AdminImage adminImage;
	  
	  private String image;
	  
	  public int getAnId() {
	    return this.anId;
	  }
	  
	  public void setAnId(int anId) {
	    this.anId = anId;
	  }
	  
	  public AdminImage getAdminImage() {
	    return this.adminImage;
	  }
	  
	  public void setAdminImage(AdminImage adminImage) {
	    this.adminImage = adminImage;
	  }
	  
	  public String getImage() {
	    return this.image;
	  }
	  
	  public void setImage(String image) {
	    this.image = image;
	  }
	  
	  public String toString() {
	    return "NewAdminImage [anId=" + this.anId + ", adminImage=" + this.adminImage + ", image=" + this.image + "]";
	  }
}
