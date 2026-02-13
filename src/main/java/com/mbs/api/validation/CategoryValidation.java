package com.mbs.api.validation;


import com.mbs.api.dto.request.CategoryRequestDTO;
import com.mbs.api.exp.AppBadRequestException;

public class CategoryValidation {
    public static void isValid(CategoryRequestDTO dto){
        if (dto.getName() == null || dto.getName().trim().length() < 2) {
            throw new AppBadRequestException("Name not valid");
        }
    }
}
