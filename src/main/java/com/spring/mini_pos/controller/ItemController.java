package com.spring.mini_pos.controller;

import com.spring.mini_pos.dto.item.ItemResponse;
import com.spring.mini_pos.service.ItemService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@AllArgsConstructor
@RequestMapping("/items")
public class ItemController {

    private final ItemService itemService;

    @GetMapping
    public ResponseEntity<List<ItemResponse>> listItems() {
        return ResponseEntity.ok(itemService.findAll());
    }

    @GetMapping("/add")
    public String addItem() {
        return "itemForm";
    }

    @GetMapping("/edit/{id}")
    public String editItem(@PathVariable Long id) {
        return "itemForm";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        return "redirect:/items";
    }
}
