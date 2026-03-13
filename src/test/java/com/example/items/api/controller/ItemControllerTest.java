package com.example.items.api.controller;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.items.api.messaging.KafkaMessagingRepositoryImpl;
import com.example.items.api.model.ItemRequestModel;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.protocol.Message;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willReturn;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
// Other useful imports
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;


import jakarta.annotation.PostConstruct;
import tools.jackson.databind.ObjectMapper;

import java.util.concurrent.CompletableFuture;

@AutoConfigureMockMvc
@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class ItemControllerTest {
	@Autowired
	MockMvc mockMvc;

	@MockitoBean
	private KafkaTemplate<String, String> kafkaTemplate;

	@InjectMocks
	private KafkaMessagingRepositoryImpl orderEventProducer;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void validName() throws Exception{
		CompletableFuture<SendResult<String, String>> future = new CompletableFuture<>();
		SendResult<String, String> sendResult = Mockito.mock(SendResult.class);

		// Complete the future immediately with a successful result (or an exception if testing error cases)
		given(kafkaTemplate.send(any(String.class), any(String.class), any(String.class)))
			.willReturn(future);
		future.complete(sendResult);

		ItemRequestModel model = new ItemRequestModel();
		model.setName("Johnny");

		String jsonContent = objectMapper.writeValueAsString(model);

		ResultActions resultActions;
		resultActions = mockMvc.perform(post("/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(jsonContent))
				.andExpect(status().isCreated());
	}
	@Test
	void blankName() throws Exception{
		ItemRequestModel model = new ItemRequestModel();
		model.setName("");

		String jsonContent = objectMapper.writeValueAsString(model);

		ResultActions resultActions;
        resultActions = mockMvc.perform(post("/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(jsonContent))
                .andExpect(status().isBadRequest());
  	//			.andExpect(jsonPath("$.fieldName", is("Error message for the field")));
	}


}
