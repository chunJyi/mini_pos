package com.spring.mini_pos.mapper;

import com.spring.mini_pos.domain.model.Item;
import com.spring.mini_pos.dto.item.ItemRequest;
import com.spring.mini_pos.dto.item.ItemResponse;
import org.springframework.stereotype.Component;

@Component
public class ItemMapper {


    public Item toEntity(ItemRequest itemRequest) {
        if (itemRequest == null) {
            return null;
        }

        Item item = new Item();
        item.setName(itemRequest.getItemName());
        item.setItemCode(itemRequest.getItemCode());
        item.setPrice(itemRequest.getPrice());
        item.setBarCode(itemRequest.getBarCode());
        item.setDescription(itemRequest.getDescription());
        return item;
    }

    public ItemResponse toResponse(Item item) {
        if (item == null) {
            return null;
        }
        ItemResponse response = new ItemResponse();
        response.setId(item.getId() != null ? item.getId().toString() : null);
        response.setName(item.getName());
        response.setItemCode(item.getItemCode());
        response.setPrice(item.getPrice());
        response.setBarCode(item.getBarCode());
        response.setDescription(item.getDescription());
        response.setCategory(item.getCategory() != null ? item.getCategory().getName() : null);
        response.setCreatedBy(item.getCreatedBy());
        response.setUpdatedBy(item.getUpdatedBy());
        response.setCreatedAt(item.getCreatedAt());
        response.setUpdatedAt(item.getUpdatedAt());
        return response;
    }
}
