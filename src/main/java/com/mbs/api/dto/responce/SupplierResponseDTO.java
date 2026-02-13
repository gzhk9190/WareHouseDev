package com.mbs.api.dto.responce;

import com.mbs.api.dto.request.SupplierRequestDTO;
import com.mbs.api.entity.SupplierEntity;
import com.mbs.api.entity.base.BaseEntity;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class SupplierResponseDTO extends SupplierRequestDTO{
    String id;
    Boolean visible;
    LocalDateTime createdDate;

    public static SupplierResponseDTO toDTO(SupplierEntity supplierEntity) {
        SupplierResponseDTO supplierResponseDTO = new SupplierResponseDTO();
        supplierResponseDTO.setId(supplierEntity.getId());
        supplierResponseDTO.setCreatedDate(supplierEntity.getCreateDate());
        supplierResponseDTO.setName(supplierEntity.getName());
        supplierResponseDTO.setPhone(supplierEntity.getPhone());
        supplierResponseDTO.setAddress(supplierEntity.getAddress());
        supplierResponseDTO.setVisible(supplierEntity.getVisible());
        return supplierResponseDTO;
    }
}
