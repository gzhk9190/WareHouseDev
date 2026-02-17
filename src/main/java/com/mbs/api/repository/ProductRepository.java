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

import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, String> {
    ProductEntity findByIdAndVisibleIsTrue(String id);

    List<ProductEntity> getAllByVisibleIsTrue();

    @Modifying
    @Transactional
    @Query("update ProductEntity set visible = ?2 where id =?1")
    void updateStatus(String id, boolean b);


    Page<ProductEntity> findAllByVisibleIsTrue(Specification<ProductEntity> specification, Pageable pageable);

    Page<ProductEntity> findAllByVisibleIsTrue(Pageable pageable);

    ProductEntity findByCategoryIdAndVisibleIsTrue(String id);

    ProductEntity findBySupplierIdAndVisibleIsTrue(String id);
}