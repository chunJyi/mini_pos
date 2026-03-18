package com.spring.mini_pos.service;

import com.spring.mini_pos.dto.item.ItemRequest;
import com.spring.mini_pos.dto.item.ItemResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ItemService {

    List<ItemResponse> findAll();

    ItemResponse findById(Long id);

    ItemResponse saveItem(ItemRequest itemRequest);

    ItemResponse updateItem(Long id, ItemRequest itemRequest);

    void deleteItem(Long id);
}
