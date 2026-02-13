package com.mbs.api.entity;

import com.mbs.api.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "product")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductEntity extends BaseEntity {
    //Product ( name, categoryId, supplierId, price, quantity ( nechtaligi ))
    @Column(nullable = false)
    String name;

    @Column(name = "category_id")
    String categoryId;

    @Column(name = "supplier_id")
    String supplierId;

    Double price;

    Integer quantity;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", insertable = false, updatable = false)
    CategoryEntity category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id", insertable = false, updatable = false)
    SupplierEntity supplier;
}
