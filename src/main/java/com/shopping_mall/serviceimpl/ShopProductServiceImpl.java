package com.shopping_mall.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.shopping_mall.dto.ShopProductRequestDTO;
import com.shopping_mall.dto.ShopProductResponseDTO;
import com.shopping_mall.entity.Item;
import com.shopping_mall.entity.Shop;
import com.shopping_mall.entity.ShopProduct;
import com.shopping_mall.repository.ItemRepository;
import com.shopping_mall.repository.ShopProductRepository;
import com.shopping_mall.repository.ShopRepository;
import com.shopping_mall.service.ShopProductService;

@Service
public class ShopProductServiceImpl implements ShopProductService {

    private final ShopProductRepository shopProductRepository;
    private final ShopRepository shopRepository;
    private final ItemRepository itemRepository;

    public ShopProductServiceImpl(ShopProductRepository shopProductRepository, ShopRepository shopRepository,
            ItemRepository itemRepository) {
        this.shopProductRepository = shopProductRepository;
        this.shopRepository = shopRepository;
        this.itemRepository = itemRepository;
    }

    @Override
    public ShopProductResponseDTO addShopProduct(ShopProductRequestDTO dto) {

        Shop shop = shopRepository.findById(dto.getShopId())
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        if (!"APPROVED".equals(shop.getShopStatus())) {
            throw new RuntimeException("Shop is not approved");
        }

        Item item = itemRepository.findById(dto.getItemId())
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (shopProductRepository.existsByShopAndItem(shop, item)) {
            throw new RuntimeException("Item already exists in this shop");
        }

        ShopProduct sp = new ShopProduct();
        sp.setShop(shop);
        sp.setItem(item);
        sp.setPrice(dto.getPrice());
        sp.setQuantity(dto.getQuantity());

        return mapToDTO(shopProductRepository.save(sp));
    }

    @Override
    public List<ShopProductResponseDTO> getProductsByShop(Long shopId) {
        return shopProductRepository.findByShop_ShopId(shopId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ShopProductResponseDTO> getProductsByItem(Long itemId) {
        return shopProductRepository.findByItem_ItemId(itemId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Boolean deleteShopProduct(Long id) {
        if (shopProductRepository.existsById(id)) {
            shopProductRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // ---------- DTO Mapper ----------
    private ShopProductResponseDTO mapToDTO(ShopProduct sp) {
        ShopProductResponseDTO dto = new ShopProductResponseDTO();

        dto.setShopProductId(sp.getShopProductId());
        dto.setShopId(sp.getShop().getShopId());
        dto.setShopName(sp.getShop().getName());
        dto.setItemId(sp.getItem().getItemId());
        dto.setItemName(sp.getItem().getName());
        dto.setPrice(sp.getPrice());
        dto.setQuantity(sp.getQuantity());

        return dto;
    }
}
