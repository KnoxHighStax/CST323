package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.Item;
import com.example.demo.repository.ItemRepository;

@Controller
@RequestMapping("/items")
public class ItemController 
{
	private final ItemRepository repo;
	private static final Logger logger = LoggerFactory.getLogger(ItemController.class);
	
	public ItemController(ItemRepository repo) 
	{
		this.repo = repo;
	}
	
	@GetMapping
	public String listItems(Model model)
	{
		logger.info("Fetching all items");
		model.addAttribute("items", repo.findAll());
		// items.html page
		return "items";
	}
	
	@GetMapping("/add")
	public String addItemForm(Model model)
	{
		model.addAttribute("item", new Item());
		return "add-item";
	}
	
	@PostMapping("/add")
	public String addItem(Item item)
	{
		logger.info("Adding item: {}", item.getName());
		repo.save(item);
		return "redirect:/items";
	}
	
	@GetMapping("/edit/{id}")
	public String editItemForm(@PathVariable Long id, Model model)
	{
		model.addAttribute("item", repo.findById(id).orElseThrow());
		return "edit-item";
	}
	
	@PostMapping("/edit/{id}")
	public String updateItem(@PathVariable Long id, Item updatedItem)
	{
		logger.info("Updating item id: {}", id);
		
		Item item = repo.findById(id).orElseThrow();
		item.setName(updatedItem.getName());
		item.setQuantity(updatedItem.getQuantity());
		item.setPrice(updatedItem.getPrice());
		repo.save(item);
		return "redirect:/items";
	}
	
	@PostMapping("/delete/{id}")
	public String deleteItem(@PathVariable Long id)
	{
		logger.info("Deleting item id: {}", id);
		
		repo.deleteById(id);
		return "redirect:/items";
	}
	
	@GetMapping("/")
	public String homeRedirect()
	{
		return "redirect:/items";
	}
}