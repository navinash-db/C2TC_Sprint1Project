package com.shopping_mall.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping_mall.entity.Item;
import com.shopping_mall.entity.Shop;
import com.shopping_mall.entity.ShopProduct;

public interface ShopProductRepository extends JpaRepository<ShopProduct, Long> {

    List<ShopProduct> findByShop_ShopId(Long shopId);

    List<ShopProduct> findByItem_ItemId(Long itemId);

	boolean existsByShopAndItem(Shop shop, Item item);
}
