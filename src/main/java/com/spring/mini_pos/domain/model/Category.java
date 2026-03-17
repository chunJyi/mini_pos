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

    @Column(nullable = false, unique = true)
    private String name;
    private String description;
}
