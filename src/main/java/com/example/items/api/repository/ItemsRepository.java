package com.example.items.api.repository;

import java.util.ArrayList;

import com.example.items.api.domain.ItemDomain;

public interface ItemsRepository {
	public void save(ItemDomain item);
	public ArrayList<ItemDomain> get();
}
