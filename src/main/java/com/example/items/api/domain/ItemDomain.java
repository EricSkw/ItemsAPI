package com.example.items.api.domain;

import java.io.Serializable;

public class ItemDomain implements Serializable{
	private static final long serialVersionUID = 1L;

	private String id;
	private String name;
	private String createdAt;
	
		
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

}
