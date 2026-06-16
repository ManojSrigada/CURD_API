package com.example.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crud.entity.ProudEntity;

import jakarta.persistence.Id;

@Repository
public interface ProudRepository extends JpaRepository<ProudEntity, Integer>{
	public ProudEntity findByProductName(String Name);
	
	

}
