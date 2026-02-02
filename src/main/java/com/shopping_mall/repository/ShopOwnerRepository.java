package com.shopping_mall.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping_mall.entity.ShopOwner;

public interface ShopOwnerRepository extends JpaRepository<ShopOwner, Long> {
	
	 Optional<ShopOwner> findByShopId(Long shopId);
	
}
