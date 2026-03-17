package com.spring.mini_pos.service;

import com.spring.mini_pos.dto.item.ItemResponse;

import java.util.List;

public interface ItemService {

    List<ItemResponse> findAll();

    ItemResponse findById(Long id);
}
