package com.shopping_mall.dto;

public class ShopRequestDTO {

	private Long requesterUserId; 
    private String name;
    private String shopCategory;
    private String leaseStatus;
    private String shopStatus;

    // getters & setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShopCategory() {
        return shopCategory;
    }

    public void setShopCategory(String shopCategory) {
        this.shopCategory = shopCategory;
    }

    public String getLeaseStatus() {
        return leaseStatus;
    }

    public void setLeaseStatus(String leaseStatus) {
        this.leaseStatus = leaseStatus;
    }

    public String getShopStatus() {
        return shopStatus;
    }

    public void setShopStatus(String shopStatus) {
        this.shopStatus = shopStatus;
    }

	public Long getRequesterUserId() {
		return requesterUserId;
	}

	public void setRequesterUserId(Long requesterUserId) {
		this.requesterUserId = requesterUserId;
	}
    
}
