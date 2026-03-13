package com.example.items.api.messaging;

import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import com.example.items.api.domain.ItemDomain;

@Component
public class KafkaMessagingRepositoryImpl implements MessagingRepository {
	
		KafkaTemplate<String, String> kafkaTemplate;
	private final Logger logger = LoggerFactory.getLogger(this.getClass());
	
	public KafkaMessagingRepositoryImpl(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	@Override
	public void sendItem(ItemDomain item) {
		
		CompletableFuture<SendResult<String, String>> future =
			  kafkaTemplate.send("items-topic", item.getId(), "Hello world: " + item.getName());
				  
		future.whenComplete((result, exception) -> { 
			if(exception != null) {
				logger.error("Failed to create item: " + exception.getMessage()); 
			} else {
	  		  	logger.info("Item created successfully: " + result.getRecordMetadata()); }
		});
				
			
		future.join();
	}

}
