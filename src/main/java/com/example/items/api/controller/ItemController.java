package com.example.items.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.items.api.model.ItemRequestModel;
import com.example.items.api.model.ItemResponseModel;
import com.example.items.api.service.ItemsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/items")
public class ItemController {
	
	ItemsService service;
	
	public ItemController(ItemsService service) {
		this.service = service;
		
	}
	
	@PostMapping
	public ResponseEntity<ItemResponseModel> createItems(@Valid @RequestBody ItemRequestModel request) {
		ItemResponseModel response = service.createItem(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping
	public ResponseEntity<List<ItemResponseModel>> getItems() {
		return ResponseEntity.status( HttpStatus.OK).body(service.getItems());
		
	}
}
