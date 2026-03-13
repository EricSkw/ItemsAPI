package com.example.items.api.messaging;

import com.example.items.api.domain.ItemDomain;

public interface MessagingRepository {
	public void sendItem(ItemDomain item);
}
