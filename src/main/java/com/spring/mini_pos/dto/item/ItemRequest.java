package com.spring.mini_pos.dto.item;

import lombok.Data;

@Data
public class ItemRequest {

    private String itemName;
    private String itemCode;
    private double price;
    private String barCode;
    private String description;
    private Long categoryId;
}
