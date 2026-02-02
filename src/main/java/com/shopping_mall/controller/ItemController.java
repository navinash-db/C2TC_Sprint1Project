package com.shopping_mall.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopping_mall.dto.ItemRequestDTO;
import com.shopping_mall.dto.ItemResponseDTO;
import com.shopping_mall.service.ItemService;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    // Add new item (master item)
    @PostMapping
    public ItemResponseDTO addItem(@RequestBody ItemRequestDTO dto) {
        return itemService.addItem(dto);
    }

    // Update item
    @PutMapping("/{id}")
    public ItemResponseDTO updateItem(
            @PathVariable Long id,
            @RequestBody ItemRequestDTO dto) {

        return itemService.updateItem(id, dto);
    }

    // Get item by ID
    @GetMapping("/{id}")
    public ItemResponseDTO getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }

    // Get all items
    @GetMapping
    public List<ItemResponseDTO> getAllItems() {
        return itemService.getAllItems();
    }

    // Delete item
    @DeleteMapping("/{id}")
    public Boolean deleteItem(@PathVariable Long id) {
        return itemService.deleteItem(id);
    }
}
