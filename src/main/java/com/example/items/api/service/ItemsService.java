package com.example.items.api.service;

import java.util.List;

import com.example.items.api.model.ItemRequestModel;
import com.example.items.api.model.ItemResponseModel;

public interface ItemsService {

	public ItemResponseModel createItem(ItemRequestModel requestModel);
	public List<ItemResponseModel> getItems();
}
