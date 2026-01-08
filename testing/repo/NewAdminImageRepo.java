package com.example.testing.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.testing.entity.NewAdminImage;

@Repository
public interface NewAdminImageRepo extends JpaRepository<NewAdminImage, Integer> {
	  @Query("from NewAdminImage c where c.adminImage.aId = :newadminaId")
	  List<NewAdminImage> findNewAdminImageByAdminImage(@Param("newadminaId") Integer paramInteger);
	}
