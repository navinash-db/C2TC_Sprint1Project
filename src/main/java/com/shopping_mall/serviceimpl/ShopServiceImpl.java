package com.shopping_mall.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.shopping_mall.dto.ShopRequestDTO;
import com.shopping_mall.dto.ShopResponseDTO;
import com.shopping_mall.entity.Shop;
import com.shopping_mall.repository.ShopRepository;
import com.shopping_mall.service.ShopService;

@Service
public class ShopServiceImpl implements ShopService {

    private final ShopRepository shopRepository;

    public ShopServiceImpl(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    @Override
    public ShopResponseDTO addShop(ShopRequestDTO dto) {
        Shop shop = new Shop();
        shop.setName(dto.getName());
        shop.setShopCategory(dto.getShopCategory());

        // BUSINESS RULE
        shop.setLeaseStatus("PENDING");
        shop.setShopStatus("PENDING");

        return mapToDTO(shopRepository.save(shop));
    }

    @Override
    public ShopResponseDTO updateShop(Long shopId, ShopRequestDTO dto) {
        Shop shop = shopRepository.findById(shopId)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        shop.setName(dto.getName());
        shop.setShopCategory(dto.getShopCategory());
        shop.setLeaseStatus(dto.getLeaseStatus());
        shop.setShopStatus(dto.getShopStatus());

        return mapToDTO(shopRepository.save(shop));
    }

    @Override
    public ShopResponseDTO getShopById(Long shopId) {
        return mapToDTO(
                shopRepository.findById(shopId)
                        .orElseThrow(() -> new RuntimeException("Shop not found")));
    }

    @Override
    public List<ShopResponseDTO> getAllShops() {
        return shopRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Boolean deleteShop(Long shopId) {
        if (shopRepository.existsById(shopId)) {
            shopRepository.deleteById(shopId);
            return true;
        }
        return false;
    }

    private ShopResponseDTO mapToDTO(Shop shop) {
        ShopResponseDTO dto = new ShopResponseDTO();
        dto.setShopId(shop.getShopId());
        dto.setName(shop.getName());
        dto.setShopCategory(shop.getShopCategory());
        dto.setLeaseStatus(shop.getLeaseStatus());
        dto.setShopStatus(shop.getShopStatus());
        return dto;
    }
}
