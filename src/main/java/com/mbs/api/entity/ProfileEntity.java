package com.mbs.api.entity;
//Profile ( name, surname, phone, password, role (ADMIN, MANAGER, WORKER), status (ACTIVE, BLOCKED))

import com.mbs.api.entity.base.BaseEntity;
import com.mbs.api.enums.GeneralStatus;
import com.mbs.api.enums.ProfileRole;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.prefs.BackingStoreException;

@Entity
@Table(name = "profile")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProfileEntity extends BaseEntity {
    @Column(nullable = false)
    String name;
    String surname;
    @Column(unique = true)
    String phone;
    @Column(nullable = false)
    String password;
    @Enumerated(EnumType.STRING)
    ProfileRole role;
    @Enumerated(EnumType.STRING)
    GeneralStatus status;
}
