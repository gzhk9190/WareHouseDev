package com.mbs.api.dto.request.filter;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductFilterRequestDTO {
    String name;
    String categoryId;
    String supplierId;
    Double priceFrom;
    Double priceTo;
    Integer quantityFrom;
    Integer quantityTo;
}