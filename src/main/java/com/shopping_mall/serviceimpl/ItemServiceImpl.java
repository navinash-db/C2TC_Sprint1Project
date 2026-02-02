package com.shopping_mall.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.shopping_mall.dto.ItemRequestDTO;
import com.shopping_mall.dto.ItemResponseDTO;
import com.shopping_mall.entity.Item;
import com.shopping_mall.repository.ItemRepository;
import com.shopping_mall.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    public ItemServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public ItemResponseDTO addItem(ItemRequestDTO dto) {
        Item item = new Item();
        item.setName(dto.getName());
        item.setCategory(dto.getCategory());
        item.setMfdDate(dto.getMfdDate());
        item.setExpDate(dto.getExpDate());

        return mapToDTO(itemRepository.save(item));
    }

    @Override
    public ItemResponseDTO updateItem(Long id, ItemRequestDTO dto) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setName(dto.getName());
        item.setCategory(dto.getCategory());
        item.setMfdDate(dto.getMfdDate());
        item.setExpDate(dto.getExpDate());

        return mapToDTO(itemRepository.save(item));
    }

    @Override
    public ItemResponseDTO getItemById(Long id) {
        return mapToDTO(
                itemRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Item not found"))
        );
    }

    @Override
    public List<ItemResponseDTO> getAllItems() {
        return itemRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Boolean deleteItem(Long id) {
        if (itemRepository.existsById(id)) {
            itemRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // ---------- Mapper ----------
    private ItemResponseDTO mapToDTO(Item item) {
        ItemResponseDTO dto = new ItemResponseDTO();
        dto.setItemId(item.getItemId());
        dto.setName(item.getName());
        dto.setCategory(item.getCategory());
        dto.setMfdDate(item.getMfdDate());
        dto.setExpDate(item.getExpDate());
        return dto;
    }
}
