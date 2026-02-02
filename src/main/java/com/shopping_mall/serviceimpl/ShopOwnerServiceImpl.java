package com.shopping_mall.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.shopping_mall.dto.ShopOwnerRequestDTO;
import com.shopping_mall.dto.ShopOwnerResponseDTO;
import com.shopping_mall.entity.ShopOwner;
import com.shopping_mall.repository.ShopOwnerRepository;
import com.shopping_mall.service.ShopOwnerService;

@Service
public class ShopOwnerServiceImpl implements ShopOwnerService {

    private final ShopOwnerRepository shopOwnerRepository;

    public ShopOwnerServiceImpl(ShopOwnerRepository shopOwnerRepository) {
        this.shopOwnerRepository = shopOwnerRepository;
    }

    @Override
    public ShopOwnerResponseDTO addShopOwner(ShopOwnerRequestDTO dto) {

        ShopOwner owner = new ShopOwner();
        owner.setUserId(dto.getUserId());
        owner.setShopId(dto.getShopId());
        owner.setAddress(dto.getAddress());

        return mapToDTO(shopOwnerRepository.save(owner));
    }

    @Override
    public ShopOwnerResponseDTO updateShopOwner(Long ownerId, ShopOwnerRequestDTO dto) {

        ShopOwner owner = shopOwnerRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("ShopOwner not found"));

        owner.setAddress(dto.getAddress());
        owner.setShopId(dto.getShopId()); // optional but logical

        return mapToDTO(shopOwnerRepository.save(owner));
    }

    @Override
    public ShopOwnerResponseDTO getShopOwnerById(Long ownerId) {
        return mapToDTO(
                shopOwnerRepository.findById(ownerId)
                        .orElseThrow(() -> new RuntimeException("ShopOwner not found"))
        );
    }

    @Override
    public List<ShopOwnerResponseDTO> getAllShopOwners() {
        return shopOwnerRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Boolean deleteShopOwner(Long ownerId) {
        if (shopOwnerRepository.existsById(ownerId)) {
            shopOwnerRepository.deleteById(ownerId);
            return true;
        }
        return false;
    }

    @Override
    public Long getShopOwnerIdByShopId(Long shopId) {
        return shopOwnerRepository.findByShopId(shopId)
                .map(ShopOwner::getOwnerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
    }

    @Override
    public Long getShopIdByShopOwnerId(Long ownerId) {
        return shopOwnerRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"))
                .getShopId();
    }

    private ShopOwnerResponseDTO mapToDTO(ShopOwner owner) {
        ShopOwnerResponseDTO dto = new ShopOwnerResponseDTO();
        dto.setOwnerId(owner.getOwnerId());
        dto.setUserId(owner.getUserId());
        dto.setShopId(owner.getShopId());
        dto.setAddress(owner.getAddress());
        return dto;
    }
}
