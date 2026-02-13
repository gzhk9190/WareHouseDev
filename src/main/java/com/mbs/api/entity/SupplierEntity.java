package com.mbs.api.entity;


import com.mbs.api.entity.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "supplier")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SupplierEntity extends BaseEntity {
    @Column(nullable = false)
    String name;
    @Column(unique = true)
    String phone;

    String address;
}
