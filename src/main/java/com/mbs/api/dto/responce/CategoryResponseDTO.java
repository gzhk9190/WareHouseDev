package com.mbs.api.dto.responce;

import com.mbs.api.dto.request.CategoryRequestDTO;
import com.mbs.api.entity.CategoryEntity;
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
public class CategoryResponseDTO extends CategoryRequestDTO{
    String id;
    Boolean visible;
    LocalDateTime createdDate;

    public static CategoryResponseDTO toDTO(CategoryEntity save) {
        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setId(save.getId());
        dto.setName(save.getName());
        dto.setVisible(save.getVisible());
        dto.setCreatedDate(LocalDateTime.now());
        return dto;
    }
}
