package com.example.testing.repo;

//import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
//import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.testing.entity.AdminImage;

@Repository
public interface AdminImageRepo extends JpaRepository<AdminImage, Integer> {
	  @Query("from AdminImage as c where c.admin.id=:adminId ")
	  Page<AdminImage> findAdminImageByAdmin(@Param("adminId") Integer paramInteger, Pageable paramPageable);
	  
	  List<AdminImage> findByNameContainingIgnoreCaseOrBrandContainingIgnoreCase(String paramString1, String paramString2);
	  
	  List<AdminImage> findAdminImageByName(String paramString);
	  
	  List<AdminImage> findAdminImageByBrandAndName(String paramString1, String paramString2);
	  
	 
	  
	  @Query("""
			  SELECT a FROM AdminImage a
			  WHERE LOWER(TRIM(a.brand)) = LOWER(TRIM(:brand))
			  AND LOWER(TRIM(a.name))  = LOWER(TRIM(:name))
			  """)
			  List<AdminImage> findExactProducts(
			      @Param("brand") String brand,
			      @Param("name") String name
			  );


	}   
