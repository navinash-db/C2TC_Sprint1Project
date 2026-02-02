package com.shopping_mall.service;

import java.util.List;

import com.shopping_mall.dto.ShopRequestDTO;
import com.shopping_mall.dto.ShopResponseDTO;

public interface ShopService {

    ShopResponseDTO addShop(ShopRequestDTO dto);

    ShopResponseDTO updateShop(Long shopId, ShopRequestDTO dto);

    ShopResponseDTO getShopById(Long shopId);

    List<ShopResponseDTO> getAllShops();

    Boolean deleteShop(Long shopId);
    
}
