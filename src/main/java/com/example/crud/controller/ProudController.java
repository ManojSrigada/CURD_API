package com.example.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.entity.ProudEntity;
import com.example.crud.service.ProudService;


@RestController
public class ProudController {
	
	@Autowired
	ProudService proudService;
	
	@PostMapping("/addProduct")
	public ResponseEntity<ProudEntity> addProducts(@RequestBody ProudEntity proudEntity){
		ProudEntity savedProduct = proudService.addProduct(proudEntity);
		return ResponseEntity.ok(savedProduct);
	}
	
	

}
