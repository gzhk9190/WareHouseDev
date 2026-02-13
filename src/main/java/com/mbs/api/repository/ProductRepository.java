package com.mbs.api.repository;

import com.mbs.api.entity.ProductEntity;
import com.mbs.api.entity.ProfileEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<ProductEntity, String> {
    ProductEntity findByIdAndVisibleIsTrue(String id);

    List<ProductEntity> getAllByVisibleIsTrue();

    @Modifying
    @Transactional
    @Query("update from ProductEntity set visible = ?2 where id =?1")
    void updateStatus(String id, boolean b);


    Page<ProfileEntity> findAllByVisibleIsTrue(Specification<ProfileEntity> specification, Pageable pageable);

    Page<ProfileEntity> findAllByVisibleIsTrue(Pageable pageable);

    ProductEntity findByCategoryIdAndVisibleIsTrue(String id);

    ProductEntity findBySupplierIdAndVisibleIsTrue(String id);
}