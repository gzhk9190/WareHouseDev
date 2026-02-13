package com.mbs.api.dto.responce;

import com.mbs.api.dto.request.StockTransactionRequestDTO;
import com.mbs.api.entity.StockTransactionEntity;
import com.mbs.api.enums.StockType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StockTransactionResponseDTO extends StockTransactionRequestDTO {
    String createdBy;
    StockType stockType;
    String id;
    Boolean visible;
    LocalDateTime createdDate;

    public static StockTransactionResponseDTO toDTO(StockTransactionEntity stockTransactionEntity) {
        StockTransactionResponseDTO stockTransactionResponseDTO = new StockTransactionResponseDTO();
        stockTransactionResponseDTO.setId(stockTransactionEntity.getId());
        stockTransactionResponseDTO.setVisible(stockTransactionEntity.getVisible());
        stockTransactionResponseDTO.setProductId(stockTransactionEntity.getProductId());
        stockTransactionResponseDTO.setQuantity(stockTransactionEntity.getQuantity());
        stockTransactionResponseDTO.setStockType(stockTransactionEntity.getStockType());
        stockTransactionResponseDTO.setCreatedBy(stockTransactionEntity.getCreatedBy());
        return stockTransactionResponseDTO;
    }
}
