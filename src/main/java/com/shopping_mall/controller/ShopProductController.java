package com.shopping_mall.controller;

import com.shopping_mall.dto.ShopProductRequestDTO;
import com.shopping_mall.dto.ShopProductResponseDTO;
import com.shopping_mall.service.ShopProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shop-products")
public class ShopProductController {

    private final ShopProductService shopProductService;

    public ShopProductController(ShopProductService shopProductService) {
        this.shopProductService = shopProductService;
    }

    // Add item to shop
    @PostMapping
    public ShopProductResponseDTO addShopProduct(@RequestBody ShopProductRequestDTO dto) {
        return shopProductService.addShopProduct(dto);
    }

    // Get all items of a shop
    @GetMapping("/shop/{shopId}")
    public List<ShopProductResponseDTO> getByShop(@PathVariable Long shopId) {
        return shopProductService.getProductsByShop(shopId);
    }

    // Get all shops selling an item
    @GetMapping("/item/{itemId}")
    public List<ShopProductResponseDTO> getByItem(@PathVariable Long itemId) {
        return shopProductService.getProductsByItem(itemId);
    }

    // Remove item from shop
    @DeleteMapping("/{id}")
    public Boolean deleteShopProduct(@PathVariable Long id) {
        return shopProductService.deleteShopProduct(id);
    }
}
