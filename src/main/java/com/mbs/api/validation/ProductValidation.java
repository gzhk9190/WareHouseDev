package com.mbs.api.validation;

import com.mbs.api.dto.request.ProductRequestDTO;
import com.mbs.api.exp.AppBadRequestException;

public class ProductValidation {
    public static void isValid(ProductRequestDTO dto) {
        if (dto.getName()==null || dto.getName().trim().isEmpty()) {
            throw new AppBadRequestException("Name Not Valid");
        }
        if (dto.getPrice()==null || dto.getPrice() <0){
            throw new AppBadRequestException("Price Not Valid");
        }
        if (dto.getQuantity()==null || dto.getQuantity() <0){
            throw new AppBadRequestException("Quantity Not Valid");
        }
    }
}
