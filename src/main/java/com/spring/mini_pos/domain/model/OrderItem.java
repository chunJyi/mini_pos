package com.spring.mini_pos.domain.model;

import com.spring.mini_pos.domain.model.baseEntity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "order_items")
public class OrderItem extends BaseEntity {

    @Id
    @SequenceGenerator(name = "cat_id",sequenceName = "cat_id",initialValue = 1,allocationSize = 100)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "cat_id")
    private Long id;
    private int quantity;
    private double price;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;
}
