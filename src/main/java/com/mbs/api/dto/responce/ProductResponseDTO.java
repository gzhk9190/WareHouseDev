package com.mbs.api.dto.responce;

import com.mbs.api.dto.request.ProductRequestDTO;
import com.mbs.api.dto.request.ProfileRequestDTO;
import com.mbs.api.entity.ProductEntity;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductResponseDTO extends ProductRequestDTO {
    String id;
    Boolean visible;
    LocalDateTime createdDate;

    public static ProductResponseDTO toDTO(ProductEntity productEntity) {
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setId(productEntity.getId());
        productResponseDTO.setName(productEntity.getName());
        productResponseDTO.setVisible(productEntity.getVisible());
        productResponseDTO.setCreatedDate(productEntity.getCreateDate());
        productResponseDTO.setCategoryId(productEntity.getCategory().getId());
        productResponseDTO.setSupplierId(productEntity.getSupplier().getId());
        productResponseDTO.setPrice(productEntity.getPrice());
        productResponseDTO.setQuantity(productEntity.getQuantity());
        return productResponseDTO;
    }
}
