package com.spring.mini_pos.service.impl;

import com.spring.mini_pos.domain.model.Category;
import com.spring.mini_pos.domain.model.Item;
import com.spring.mini_pos.dto.item.ItemRequest;
import com.spring.mini_pos.dto.item.ItemResponse;
import com.spring.mini_pos.exception.ResourceNotFoundException;
import com.spring.mini_pos.mapper.ItemMapper;
import com.spring.mini_pos.repository.CategoryRepository;
import com.spring.mini_pos.repository.ItemRepository;
import com.spring.mini_pos.service.ItemService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final CategoryRepository categoryRepository;
    private final ItemMapper itemMapper;

    @Override
    public List<ItemResponse> findAll() {
        return itemRepository.findAll().stream().map(itemMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public ItemResponse findById(Long id) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
        return itemMapper.toResponse(item);
    }

    @Override
    public ItemResponse saveItem(ItemRequest itemRequest) {
        Category category = categoryRepository.findById(itemRequest.getCategoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + itemRequest.getCategoryId()));
        Item item = itemMapper.toEntity(itemRequest);
        item.setCategory(category);
        Item savedItem = itemRepository.save(item);
        return itemMapper.toResponse(savedItem);
    }

    @Override
    public ItemResponse updateItem(Long id, ItemRequest itemRequest) {
        Item existingItem = itemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));

        existingItem.setName(itemRequest.getItemName());
        existingItem.setItemCode(itemRequest.getItemCode());
        existingItem.setPrice(itemRequest.getPrice());
        existingItem.setBarCode(itemRequest.getBarCode());
        existingItem.setDescription(itemRequest.getDescription());

        if (itemRequest.getCategoryId() != null) {
            Category category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
            existingItem.setCategory(category);
        }

        Item updatedItem = itemRepository.save(existingItem);
        return itemMapper.toResponse(updatedItem);
    }

    @Override
    public void deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Item not found with id: " + id);
        }
        itemRepository.deleteById(id);
    }
}
