package com.mbs.api.controller;

import com.mbs.api.dto.request.ProductRequestDTO;
import com.mbs.api.dto.request.filter.ProductFilterRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.ProductResponseDTO;
import com.mbs.api.dto.responce.ProductResponseDTO;
import com.mbs.api.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
@Tag(name = "Product Management", description = "Mahsulotlar bilan ishlash uchun Manager va Worker API'lari")
public class ProductController {

    private final ProductService service;

    @PreAuthorize(value = "hasRole('ROLE_MANAGER')")
    @PostMapping("")
    @Operation(summary = "Yangi mahsulot yaratish", description = "Faqat Managerlar yangi mahsulot qo'shishi mumkin")
    public ApiResponse<ProductResponseDTO> createCategory(@RequestBody ProductRequestDTO dto) {
        return ApiResponse.success(service.create(dto));
    }

    @PreAuthorize(value = "hasRole('ROLE_MANAGER')")
    @PutMapping("/{id}")
    @Operation(summary = "Mahsulotni yangilash", description = "ID bo'yicha mahsulot ma'lumotlarini o'zgartirish")
    public ApiResponse<ProductResponseDTO> updateCategory(
            @Parameter(description = "Mahsulot ID'si") @PathVariable String id,
            @RequestBody ProductRequestDTO dto) {
        return ApiResponse.success(service.update(id, dto));
    }

    @PreAuthorize(value = "hasRole('ROLE_MANAGER')")
    @PutMapping("/delete/{id}")
    @Operation(summary = "Mahsulotni o'chirish", description = "ID bo'yicha mahsulotni tizimdan o'chirish (soft delete)")
    public ApiResponse<Boolean> deleteCategory(@Parameter(description = "Mahsulot ID'si") @PathVariable String id) {
        return ApiResponse.success(service.delete(id));
    }

    @PreAuthorize(value = "hasRole('ROLE_MANAGER')")
    @GetMapping("/{id}")
    @Operation(summary = "Mahsulotni olish", description = "ID bo'yicha mahsulotning to'liq ma'lumotlarini ko'rish")
    public ApiResponse<ProductResponseDTO> getCategory(@Parameter(description = "Mahsulot ID'si") @PathVariable String id) {
        return ApiResponse.success(service.getById(id));
    }

    @PreAuthorize(value = "hasAnyRole('ROLE_MANAGER','ROLE_WORKER')")
    @GetMapping("/getAll")
    @Operation(summary = "Barcha mahsulotlar ro'yxati", description = "Manager va Workerlar uchun barcha mahsulotlarni qaytaradi")
    public ApiResponse<List<ProductResponseDTO>> getAll() {
        return ApiResponse.success(service.getAll());
    }

    @PreAuthorize(value = "hasRole('ROLE_MANAGER')")
    @PostMapping("/filter/{page}/{size}")
    @Operation(summary = "Filtr va Sahifalash", description = "Mahsulotlarni turli parametrlar bo'yicha qidirish va sahifalarga bo'lib olish")
    public ApiResponse<Page<ProductResponseDTO>> filter(
            @RequestBody ProductFilterRequestDTO dto,
            @Parameter(description = "Sahifa raqami (0 dan boshlanadi)") @PathVariable String page,
            @Parameter(description = "Har bir sahifadagi elementlar soni") @PathVariable String size) {
        return service.filter(dto, Integer.parseInt(page), Integer.parseInt(size));
    }

    @PreAuthorize(value = "hasRole('ROLE_MANAGER')")
    @GetMapping("/pagination")
    @Operation(summary = "Standart Pagination", description = "Spring Data Pageable yordamida mahsulotlarni olish")
    public ApiResponse<Page<ProductResponseDTO>> getPaginationList(Pageable pageable) {
        return ApiResponse.success(service.pagination(pageable));
    }
}