package com.example.items.api.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.items.api.domain.ItemDomain;

@Component
public class ItemsInMemoryRepositoryImpl implements ItemsRepository{

	private HashMap<String, ItemDomain> database = new HashMap<String, ItemDomain>();
	
	@Override
	public void save(ItemDomain item) {
		// TODO Auto-generated method stub
		database.put(item.getId(), item);
	}
	
	@Override
	public ArrayList<ItemDomain> get() {
		var data = database.values();
		

	    return database.values()
	      .stream()
	      .collect(Collectors.toCollection(ArrayList::new));
			
	}
}
