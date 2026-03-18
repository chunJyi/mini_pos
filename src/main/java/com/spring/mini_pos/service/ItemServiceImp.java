package com.spring.mini_pos.service;

import com.spring.mini_pos.dto.item.ItemRequest;
import com.spring.mini_pos.dto.item.ItemResponse;
import com.spring.mini_pos.domain.model.Item;
import com.spring.mini_pos.repository.ItemRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ItemServiceImp implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public List<ItemResponse> findAll() {
        List<ItemResponse> items = new ArrayList<>();
        return items;
    }

    @Override
    public ItemResponse findById(Long id) {
        return null;
    }

    @Override
    public ItemResponse saveItem(ItemRequest itemRequest) {

        return null;
    }

    @Override
    public ItemResponse updateItem(Long id, ItemRequest itemRequest) {
        return null;
    }

    @Override
    public void deleteItem(Long id) {

    }
}
