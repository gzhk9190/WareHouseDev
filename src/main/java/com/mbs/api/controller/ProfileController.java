package com.mbs.api.controller;

import com.mbs.api.dto.request.ProfileRequestDTO;
import com.mbs.api.dto.request.filter.ProfileFilterRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.ProfileResponseDTO;
import com.mbs.api.service.ProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/profile")
@Tag(name = "Profile Management", description = "Foydalanuvchi profillarini boshqarish (faqat Adminlar uchun)")
public class ProfileController {

    private final ProfileService service;

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @PostMapping("")
    @Operation(summary = "Yangi profil yaratish",
            description = "Admin tomonidan tizimga yangi foydalanuvchi/xodim qo'shish")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Profil muvaffaqiyatli yaratildi"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Ruxsat yo'q (Faqat ADMIN)")
    })
    public ApiResponse<ProfileResponseDTO> createProfile(@RequestBody ProfileRequestDTO dto) {
        return ApiResponse.success(service.create(dto));
    }

    @PreAuthorize(value = "hasRole('ROLE_ADMIN')")
    @PostMapping("/filter/{page}/{size}")
    @Operation(summary = "Profillarni filtrlash",
            description = "Foydalanuvchilarni turli parametrlar (ism, familiya, login va h.k.) bo'yicha qidirish va sahifalash")
    public ApiResponse<Page<ProfileResponseDTO>> filter(
            @RequestBody ProfileFilterRequestDTO dto,
            @Parameter(description = "Kerakli sahifa raqami", example = "0") @PathVariable String page,
            @Parameter(description = "Sahifadagi elementlar soni", example = "10") @PathVariable String size) {
        return service.filter(dto, Integer.parseInt(page), Integer.parseInt(size));
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/pagination")
    @Operation(summary = "Profillar paginatsiyasi",
            description = "Barcha profillarni sahifalangan holatda olish")
    public ApiResponse<Page<ProfileResponseDTO>> getPaginationList(Pageable pageable) {
        return ApiResponse.success(service.pagination(pageable));
    }
}