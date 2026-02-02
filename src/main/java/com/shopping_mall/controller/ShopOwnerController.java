package com.shopping_mall.controller;

import com.shopping_mall.dto.ShopOwnerRequestDTO;
import com.shopping_mall.dto.ShopOwnerResponseDTO;
import com.shopping_mall.service.ShopOwnerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shop-owners")
public class ShopOwnerController {

    private final ShopOwnerService shopOwnerService;

    public ShopOwnerController(ShopOwnerService shopOwnerService) {
        this.shopOwnerService = shopOwnerService;
    }

    @PostMapping
    public ShopOwnerResponseDTO addShopOwner(@RequestBody ShopOwnerRequestDTO dto) {
        return shopOwnerService.addShopOwner(dto);
    }

    @GetMapping("/{id}")
    public ShopOwnerResponseDTO getShopOwner(@PathVariable Long id) {
        return shopOwnerService.getShopOwnerById(id);
    }

    @GetMapping
    public List<ShopOwnerResponseDTO> getAllShopOwners() {
        return shopOwnerService.getAllShopOwners();
    }

    @PutMapping("/{id}")
    public ShopOwnerResponseDTO updateShopOwner(@PathVariable Long id, @RequestBody ShopOwnerRequestDTO dto) {
        return shopOwnerService.updateShopOwner(id, dto);
    }

    @DeleteMapping("/{id}")
    public Boolean deleteShopOwner(@PathVariable Long id) {
        return shopOwnerService.deleteShopOwner(id);
    }

    @GetMapping("/by-shop/{shopId}")
    public Long getShopOwnerIdByShop(@PathVariable Long shopId) {
        return shopOwnerService.getShopOwnerIdByShopId(shopId);
    }

    @GetMapping("/{ownerId}/shop")
    public Long getShopIdByOwner(@PathVariable Long ownerId) {
        return shopOwnerService.getShopIdByShopOwnerId(ownerId);
    }

}
