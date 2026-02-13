package com.mbs.api.repository;

import com.mbs.api.entity.SupplierEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.Arrays;
import java.util.List;

public interface SupplierRepository extends JpaRepository<SupplierEntity, String> {
    SupplierEntity findByIdAndVisibleIsTrue(String id);

    @Modifying
    @Transactional
    @Query("update from SupplierEntity set visible = ?2 where id=?2")
    void updateStatus(String id, boolean b);

    List<SupplierEntity> getAllByVisibleIsTrue();
}