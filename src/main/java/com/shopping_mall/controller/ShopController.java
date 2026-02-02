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

import com.shopping_mall.dto.ShopRequestDTO;
import com.shopping_mall.dto.ShopResponseDTO;
import com.shopping_mall.service.ShopService;

@RestController
@RequestMapping("/shops")
public class ShopController {

    private final ShopService shopService;

    public ShopController(ShopService shopService) {
        this.shopService = shopService;
    }

    // Create shop
    @PostMapping
    public ShopResponseDTO addShop(@RequestBody ShopRequestDTO dto) {
        return shopService.addShop(dto);
    }

    // Update shop
    @PutMapping("/{shopId}")
    public ShopResponseDTO updateShop(@PathVariable Long shopId, @RequestBody ShopRequestDTO dto) {
        return shopService.updateShop(shopId, dto);
    }

    // Get shop by ID
    @GetMapping("/{shopId}")
    public ShopResponseDTO getShop(@PathVariable Long shopId) {
        return shopService.getShopById(shopId);
    }

    // Get all shops
    @GetMapping
    public List<ShopResponseDTO> getAllShops() {
        return shopService.getAllShops();
    }

    // Delete shop
    @DeleteMapping("/{shopId}")
    public Boolean deleteShop(@PathVariable Long shopId) {
        return shopService.deleteShop(shopId);
    }

}
