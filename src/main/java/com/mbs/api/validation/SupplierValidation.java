package com.mbs.api.validation;

import com.mbs.api.dto.request.SupplierRequestDTO;
import com.mbs.api.exp.AppBadRequestException;

public class SupplierValidation {
    public static void isValid(SupplierRequestDTO dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty() || dto.getName().trim().length() < 3) {
            throw new AppBadRequestException("Name Not Valid");
        }
        if (dto.getPhone() == null || dto.getPhone().trim().isEmpty() || dto.getPhone().trim().length() < 7) {
            throw new AppBadRequestException("Phone Not Valid");
        }
        if (dto.getAddress() == null || dto.getAddress().trim().isEmpty() || dto.getAddress().trim().length() < 3) {
            throw new AppBadRequestException("Address Not Valid");
        }
    }
}
