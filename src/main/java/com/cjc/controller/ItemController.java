package com.cjc.controller;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cjc.model.Item;
import com.cjc.service.ItemService;

@RestController
@RequestMapping("/api/items")
public class ItemController {

	 private ItemService service;

	    public ItemController(ItemService service) {
	        this.service = service;
	    }

	    // Add Item
	    @PostMapping("/items")
	    public ResponseEntity<Item> addItem(@Valid @RequestBody Item item) {
	    	Item savedItem = service.saveItem(item);
	        return new ResponseEntity<Item>(savedItem,HttpStatus.CREATED);
	    }

	    // Get Item by ID
	    @GetMapping("/items/{id}")
	    public ResponseEntity<Item> getItem(@PathVariable int id) {
	       Item dbItem=service.getItemByID(id);
	       return new ResponseEntity<Item>(dbItem,HttpStatus.OK);
	    }
}
