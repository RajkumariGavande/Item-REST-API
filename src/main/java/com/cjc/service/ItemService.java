package com.cjc.service;

import com.cjc.model.Item;

public interface ItemService {

	Item saveItem(Item item);

	Item getItemByID(int id);

}
