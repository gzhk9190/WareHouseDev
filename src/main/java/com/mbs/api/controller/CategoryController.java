package com.mbs.api.controller;

import com.mbs.api.dto.request.CategoryRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.CategoryResponseDTO;
import com.mbs.api.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/category")
// Swagger UI da kontroller nomi va tavsifi
@Tag(name = "Category Management", description = "Kategoriyalarni boshqarish uchun admin API'lari")
public class CategoryController {

    private final CategoryService service;

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @PostMapping("")
    @Operation(summary = "Yangi kategoriya yaratish", description = "Admin tomonidan yangi kategoriya qo'shish")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Kategoriya muvaffaqiyatli yaratildi"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Ruxsat yo'q (Faqat ADMIN)")
    })
    public ApiResponse<CategoryResponseDTO> createCategory(@RequestBody CategoryRequestDTO dto) {
        return ApiResponse.success(service.create(dto));
    }

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @PutMapping("/{id}")
    @Operation(summary = "Kategoriyani yangilash", description = "Mavjud kategoriyani ID bo'yicha yangilash")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Kategoriya yangilandi"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Kategoriya topilmadi"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Ruxsat yo'q (Faqat ADMIN)")
    })
    public ApiResponse<CategoryResponseDTO> updateCategory(
            @Parameter(description = "Yangilanadigan kategoriya ID'si") @PathVariable String id,
            @RequestBody CategoryRequestDTO dto) {
        return ApiResponse.success(service.update(id, dto));
    }

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @PutMapping("/delete/{id}")
    @Operation(summary = "Kategoriyani o'chirish (o'chirilgan deb belgilash)", description = "ID bo'yicha kategoriyani o'chirish")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Kategoriya o'chirildi"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Ruxsat yo'q (Faqat ADMIN)")
    })
    public ApiResponse<Boolean> deleteCategory(
            @Parameter(description = "O'chiriladigan kategoriya ID'si") @PathVariable String id) {
        return ApiResponse.success(service.delete(id));
    }

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @GetMapping("/{id}")
    @Operation(summary = "Kategoriyani olish", description = "ID bo'yicha bitta kategoriyani ma'lumotlarini olish")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Kategoriya topildi"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Kategoriya topilmadi")
    })
    public ApiResponse<CategoryResponseDTO> getCategory(
            @Parameter(description = "Kategoriya ID'si") @PathVariable String id) {
        return ApiResponse.success(service.getById(id));
    }

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @GetMapping("/getAll")
    @Operation(summary = "Barcha kategoriyalarni olish", description = "Ro'yxatdagi barcha kategoriyalarni qaytaradi")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Kategoriyalar ro'yxati muvaffaqiyatli qaytarildi")
    public ApiResponse<List<CategoryResponseDTO>> getAll() {
        return ApiResponse.success(service.getAll());
    }
}