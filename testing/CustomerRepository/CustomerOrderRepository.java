package com.example.testing.CustomerRepository;

import com.example.testing.CustomerEntity.CustomerOrder;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Integer> {
	  @Query("from CustomerOrder as c where c.adminImage.aId =:aId")
	  List<CustomerOrder> findCustomerOrderByAdminImage(@Param("aId") int paramInt);
	}
