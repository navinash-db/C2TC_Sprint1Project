package com.shopping_mall.service;

import java.util.List;

import com.shopping_mall.dto.ShopProductRequestDTO;
import com.shopping_mall.dto.ShopProductResponseDTO;

public interface ShopProductService {

    ShopProductResponseDTO addShopProduct(ShopProductRequestDTO dto);

    List<ShopProductResponseDTO> getProductsByShop(Long shopId);

    List<ShopProductResponseDTO> getProductsByItem(Long itemId);

    Boolean deleteShopProduct(Long id);
}
