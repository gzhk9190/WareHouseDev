package com.mbs.api.repository;

import com.mbs.api.dto.responce.StockTransactionResponseDTO;
import com.mbs.api.entity.StockTransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

import java.util.List;

public interface StockTransactionRepository extends JpaRepository<StockTransactionEntity, String> {
    List<StockTransactionEntity> getAllByVisibleIsTrue();
}