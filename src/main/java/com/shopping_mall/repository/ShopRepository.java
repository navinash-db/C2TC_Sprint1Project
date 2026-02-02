package com.shopping_mall.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping_mall.entity.Shop;

public interface ShopRepository extends JpaRepository<Shop, Long> {
}
