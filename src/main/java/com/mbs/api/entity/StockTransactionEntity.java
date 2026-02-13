package com.mbs.api.entity;

import com.mbs.api.entity.base.BaseEntity;
import com.mbs.api.enums.StockType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "stock")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StockTransactionEntity extends BaseEntity {
    //StockTransaction ( productId, type (IN, OUT), quantity ( nechtaligi ), createdBy ( profileId ))
    @Column(name = "product_id")
    String productId;

    @Enumerated(EnumType.STRING)
    @Column(name = "stock_type")
    StockType stockType;

    Integer quantity;

    @Column(name = "profile_id")
    String createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", insertable = false, updatable = false)
    ProductEntity product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id", insertable = false, updatable = false)
    ProfileEntity createdBY;
}
