package com.spring.mini_pos.domain.model;

import com.spring.mini_pos.domain.model.baseEntity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity(name = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "orders")
public class Order extends BaseEntity {

    @Id
    @SequenceGenerator(name = "cat_id",sequenceName = "cat_id",initialValue = 1,allocationSize = 100)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "cat_id")
    private Long id;
    private long orderId;
    private double totalAmount;
    private String paymentMethod;
    private String status;
    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;
    @ManyToOne
    @JoinColumn(name = "staff_id")
    private Staff staff;
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderItem> orderItems;
}
