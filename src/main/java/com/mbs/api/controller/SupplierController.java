package com.mbs.api.controller;

import com.mbs.api.dto.request.SupplierRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.SupplierResponseDTO;
import com.mbs.api.service.SupplierService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/supplier")
@Tag(name = "Supplier Management", description = "Ta'minotchilar bilan ishlash bo'limi (faqat Adminlar uchun)")
public class SupplierController {

    private final SupplierService service;

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @PostMapping("")
    @Operation(summary = "Yangi ta'minotchi qo'shish", description = "Tizimga yangi mahsulot yetkazib beruvchini ro'yxatga olish")
    public ApiResponse<SupplierResponseDTO> createCategory(@RequestBody SupplierRequestDTO dto) {
        return ApiResponse.success(service.create(dto));
    }

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @PutMapping("/{id}")
    @Operation(summary = "Ta'minotchi ma'lumotlarini tahrirlash", description = "ID bo'yicha mavjud ta'minotchi ma'lumotlarini yangilash")
    public ApiResponse<SupplierResponseDTO> updateCategory(
            @Parameter(description = "Ta'minotchi ID'si") @PathVariable String id,
            @RequestBody SupplierRequestDTO dto) {
        return ApiResponse.success(service.update(id, dto));
    }

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @PutMapping("/delete/{id}")
    @Operation(summary = "Ta'minotchini o'chirish", description = "ID bo'yicha ta'minotchini o'chirilgan deb belgilash")
    public ApiResponse<Boolean> deleteCategory(@Parameter(description = "Ta'minotchi ID'si") @PathVariable String id) {
        return ApiResponse.success(service.delete(id));
    }

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @GetMapping("/{id}")
    @Operation(summary = "Ta'minotchini olish", description = "ID bo'yicha ta'minotchi haqida to'liq ma'lumot olish")
    public ApiResponse<SupplierResponseDTO> getCategory(@Parameter(description = "Ta'minotchi ID'si") @PathVariable String id) {
        return ApiResponse.success(service.getById(id));
    }

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @GetMapping("/getAll")
    @Operation(summary = "Barcha ta'minotchilar ro'yxati", description = "Tizimdagi barcha yetkazib beruvchilarni olish")
    public ApiResponse<List<SupplierResponseDTO>> getAll() {
        return ApiResponse.success(service.getAll());
    }
}