package com.example.items.api.service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Service;

import com.example.items.api.domain.ItemDomain;
import com.example.items.api.messaging.MessagingRepository;
import com.example.items.api.model.ItemRequestModel;
import com.example.items.api.model.ItemResponseModel;
import com.example.items.api.repository.ItemsRepository;

@Service
public class ItemsServiceImpl implements ItemsService {
	
	private ItemsRepository repository;
	private MessagingRepository messaging; 
	
	public ItemsServiceImpl(ItemsRepository repository, MessagingRepository messaging) {
		this.repository = repository;
		this.messaging = messaging;
	}
	

	@Override
	public ItemResponseModel createItem(ItemRequestModel requestModel) {

		// TODO Auto-generated method stub
		// Missing transaction
		String itemId = UUID.randomUUID().toString();
		
			
		ModelMapper mapper = new ModelMapper();
		//mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
		
		Instant now = Instant.now();
        String formattedTime = DateTimeFormatter.ISO_INSTANT.format(now);

        System.out.println("Formatted Instant: " + formattedTime);
		
		ItemDomain domain = mapper.map(requestModel, ItemDomain.class);
		domain.setId(itemId); 
		domain.setCreatedAt(formattedTime);
		repository.save(domain);
		
		messaging.sendItem(domain);
		
		ItemResponseModel response = mapper.map(domain, ItemResponseModel.class);

		return response;
	}


	@Override
	public List<ItemResponseModel> getItems() {
		// TODO Auto-generated method stub
		List<ItemDomain> items = repository.get();
		List<ItemResponseModel> result = new ArrayList<ItemResponseModel>();
		
		//TODO: Use a mapper
		for (ItemDomain item: items) {
			result.add(new ItemResponseModel(item.getId(), item.getName(), item.getCreatedAt()));
		}
				 
		return result;
	} 
	

}
