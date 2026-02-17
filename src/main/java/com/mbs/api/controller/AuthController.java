package com.mbs.api.controller;

import com.mbs.api.dto.request.auth.AuthRequestDTO;
import com.mbs.api.dto.request.auth.RegistrationRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication", description = "Foydalanuvchilarni ro'yxatdan o'tkazish va tizimga kirish API'lari")
public class AuthController {

    @Autowired
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/registration")
    @Operation(summary = "Yangi foydalanuvchini ro'yxatdan o'tkazish",
            description = "Faqat ROLE_USER huquqiga ega foydalanuvchilar yangi foydalanuvchi qo'shishi mumkin")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Foydalanuvchi muvaffaqiyatli ro'yxatdan o'tdi"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Noto'g'ri so'rov ma'lumotlari"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Ruxsat yo'q (Forbidden)")
    })
    public ApiResponse<String> register(@RequestBody RegistrationRequestDTO dto) {
        return authService.registration(dto);
    }

    @PostMapping("/login")
    @Operation(summary = "Tizimga kirish (Login)",
            description = "Foydalanuvchi foydalanuvchi nomi va paroli orqali tizimga kiradi va JWT token oladi")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Muvaffaqiyatli kirish"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Login yoki parol noto'g'ri")
    })
    public ResponseEntity<?> login(@RequestBody AuthRequestDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }
}
