package com.shopping_mall.dto;

public class ShopProductResponseDTO {

    private Long shopProductId;

    private Long shopId;
    private String shopName;

    private Long itemId;
    private String itemName;

    private Double price;
    private Integer quantity;
    
    // getters & setters
    
	public Long getShopProductId() {
		return shopProductId;
	}
	public void setShopProductId(Long shopProductId) {
		this.shopProductId = shopProductId;
	}
	public Long getShopId() {
		return shopId;
	}
	public void setShopId(Long shopId) {
		this.shopId = shopId;
	}
	public String getShopName() {
		return shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}
	public Long getItemId() {
		return itemId;
	}
	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}
