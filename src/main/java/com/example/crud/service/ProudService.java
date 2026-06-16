package com.example.crud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.crud.repository.ProudRepository;
import com.example.crud.entity.ProudEntity;

@Service
public class ProudService {

	@Autowired
	ProudRepository proudRepository;
	
	public ProudEntity addProduct(ProudEntity product) {
		return proudRepository.save(product);
	}
	
	public ProudEntity getProductName(ProudEntity product) {
		return proudRepository.findByProductName(Name);
		
	}
	
}
