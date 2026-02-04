package com.cjc.service;

import org.springframework.stereotype.Service;

import com.cjc.model.Item;
import com.cjc.repository.ItemRepository;

@Service
public class ItemServiceImpl implements ItemService{

	private ItemRepository itemRepository;
	
	public ItemServiceImpl(ItemRepository itemRepository) {
		super();
		this.itemRepository = itemRepository;
	}

	@Override
	public Item saveItem(Item item) {
		Item savedItem = itemRepository.save(item);
		return savedItem;
	}

	@Override
	public Item getItemByID(int id) {
		Item dbItem=itemRepository.findById(id).get();
		return dbItem;
	}
	
	
	
	
}
