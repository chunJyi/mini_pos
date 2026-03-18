package com.spring.mini_pos.domain.model;

import com.spring.mini_pos.domain.model.baseEntity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Builder
public class Category extends BaseEntity {

    @Id
    @SequenceGenerator(name = "category_seq_gen",sequenceName = "category_seq",initialValue = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "category_seq_gen")
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;
    private String description;
}
