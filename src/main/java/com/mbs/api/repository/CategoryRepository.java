package com.mbs.api.repository;

import com.mbs.api.dto.responce.CategoryResponseDTO;
import com.mbs.api.entity.CategoryEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<CategoryEntity, String> {
    CategoryEntity findByIdAndVisibleIsTrue(String id);

    @Transactional
    @Modifying
    @Query("update from CategoryEntity set visible = ?2 where id =?1")
    void updateStatus(String id, boolean b);

    List<CategoryEntity> getAllByVisibleIsTrue();

    CategoryEntity getByNameAndVisibleIsTrue(String name);
}