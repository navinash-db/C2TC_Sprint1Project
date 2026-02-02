package com.shopping_mall.dto;

import java.time.LocalDate;

public class ItemResponseDTO {

    private Long itemId;
    private String name;
    private String category;
    private LocalDate mfdDate;
    private LocalDate expDate;

    // getters & setters
    public Long getItemId() {
        return itemId;
    }
    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public LocalDate getMfdDate() {
        return mfdDate;
    }
    public void setMfdDate(LocalDate mfdDate) {
        this.mfdDate = mfdDate;
    }
    public LocalDate getExpDate() {
        return expDate;
    }
    public void setExpDate(LocalDate expDate) {
        this.expDate = expDate;
    }
}
