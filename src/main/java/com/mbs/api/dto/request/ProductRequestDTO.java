package com.mbs.api.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductRequestDTO {
    String name;
    String categoryId;
    String supplierId;
    Double price;
    Integer quantity;
}
