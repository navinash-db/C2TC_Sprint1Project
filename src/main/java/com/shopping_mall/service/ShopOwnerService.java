package com.shopping_mall.service;

import java.util.List;

import com.shopping_mall.dto.ShopOwnerRequestDTO;
import com.shopping_mall.dto.ShopOwnerResponseDTO;

public interface ShopOwnerService {

    ShopOwnerResponseDTO addShopOwner(ShopOwnerRequestDTO dto);

    ShopOwnerResponseDTO updateShopOwner(Long ownerId, ShopOwnerRequestDTO dto);

    ShopOwnerResponseDTO getShopOwnerById(Long ownerId);

    List<ShopOwnerResponseDTO> getAllShopOwners();

    Boolean deleteShopOwner(Long ownerId);
    
    Long getShopOwnerIdByShopId(Long shopId);
        
    Long getShopIdByShopOwnerId(Long ownerId);

}
