package com.shopping_mall.service;

import java.util.List;

import com.shopping_mall.dto.ItemRequestDTO;
import com.shopping_mall.dto.ItemResponseDTO;

public interface ItemService {

    ItemResponseDTO addItem(ItemRequestDTO dto);

    ItemResponseDTO updateItem(Long id, ItemRequestDTO dto);

    ItemResponseDTO getItemById(Long id);

    List<ItemResponseDTO> getAllItems();

    Boolean deleteItem(Long id);
}
