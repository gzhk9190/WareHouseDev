package com.mbs.api.controller;

import com.mbs.api.dto.request.StockTransactionRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.StockTransactionResponseDTO;
import com.mbs.api.service.StockTransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/stock")
@Tag(name = "Stock Management", description = "Ombor harakatlari: kirim va chiqim")
public class StockTransactionController {

    private final StockTransactionService service;

    @PreAuthorize(value = "hasAnyRole('ROLE_MANAGER')")
    @PostMapping("/in")
    @Operation(summary = "Omborga kirim qilish", description = "Mahsulotlarni omborga qo'shish (kirim)")
    public ApiResponse<StockTransactionResponseDTO> in(@RequestBody StockTransactionRequestDTO stockTransactionRequestDTO) {
        return ApiResponse.success(service.in(stockTransactionRequestDTO));
    }

    @PreAuthorize(value = "hasAnyRole('ROLE_MANAGER')")
    @PostMapping("/out")
    @Operation(summary = "Ombordan chiqim qilish", description = "Mahsulotlarni ombordan olib chiqish (chiqim)")
    public ApiResponse<StockTransactionResponseDTO> out(@RequestBody StockTransactionRequestDTO stockTransactionRequestDTO) {
        return ApiResponse.success(service.out(stockTransactionRequestDTO));
    }

    @PreAuthorize(value = "hasRole('ROLE_MANAGER')")
    @GetMapping("/history")
    @Operation(summary = "Ombor tarixi", description = "Barcha kirim va chiqim harakatlari tarixini ko'rish")
    public ApiResponse<List<StockTransactionResponseDTO>> history() {
        return ApiResponse.success(service.his());
    }
}