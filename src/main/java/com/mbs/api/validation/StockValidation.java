package com.mbs.api.validation;

import com.mbs.api.dto.request.StockTransactionRequestDTO;
import com.mbs.api.exp.AppBadRequestException;

public class StockValidation {
    public static void isValid(StockTransactionRequestDTO req) {
        if (req.getQuantity() <= 0) throw  new AppBadRequestException("Quantity must be greater than 0");
    }
}
