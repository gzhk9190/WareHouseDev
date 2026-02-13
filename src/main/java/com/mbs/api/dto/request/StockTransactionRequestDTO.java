package com.mbs.api.dto.request;

import com.mbs.api.enums.StockType;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StockTransactionRequestDTO {
    String productId;
    Integer quantity;
}
