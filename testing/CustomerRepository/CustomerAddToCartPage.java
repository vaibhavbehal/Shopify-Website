package com.example.testing.CustomerRepository;

import org.springframework.data.jpa.repository.JpaRepository;

//import com.example.testing.CustomerEntity.CartTable;
import java.util.List;
//import org.springframework.data.jpa.repository.JpaRepository;  
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.testing.CustomerEntity.CartTable;

@Repository
public interface CustomerAddToCartPage extends JpaRepository<CartTable, Integer> {
	  @Query("from CartTable as c where c.customer.customerid=:customerid")
	  List<CartTable> findCartTableByCustomer(@Param("customerid") int paramInt);
	  
	  @Query("from CartTable as c where c.adminImage.aId=:aId")
	  List<CartTable> findCartTableByAdminImage(@Param("aId") int paramInt);
	}