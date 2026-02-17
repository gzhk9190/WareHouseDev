package com.mbs.api.service;

import com.mbs.api.dto.request.auth.AuthRequestDTO;
import com.mbs.api.dto.request.auth.RegistrationRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.ProfileResponseDTO;
import com.mbs.api.entity.ProfileEntity;
import com.mbs.api.enums.GeneralStatus;
import com.mbs.api.enums.ProfileRole;
import com.mbs.api.exp.*;
import com.mbs.api.repository.ProfileRepository;
import com.mbs.api.util.JwtUtil;
import com.mbs.api.validation.RegistrationValidation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    @Autowired
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private final ProfileRepository profileRepository;

    private final Random random;

    public ApiResponse<String> registration(RegistrationRequestDTO dto) {
        RegistrationValidation.isValid(dto);
        ProfileEntity profileEntity = profileRepository.findByPhoneAndVisibleIsTrue(dto.getPhone());

        if (Objects.nonNull(profileEntity)) {
            throw new EmailAlreadyExistsException("Phone Already Exists");
        }
        ProfileEntity entity = new ProfileEntity();
        entity.setPassword(passwordEncoder.encode(dto.getPassword()));
        entity.setName(dto.getName());
        entity.setSurname(dto.getSurname());
        entity.setPhone(dto.getPhone());
        entity.setRole(ProfileRole.ROLE_WORKER);
        entity.setStatus(GeneralStatus.ACTIVE);
        profileRepository.save(entity);
        return ApiResponse.success("Ro'yxatdan o'tdingiz");
    }

    // AuthRequestDTO (faqat phone va password bor deb hisoblaymiz)
// ProfileResponseDTO (ichida token maydoni bo'lishi kerak)

    public ProfileResponseDTO login(AuthRequestDTO dto) {
        // 1. Foydalanuvchini telefoni bo'yicha bazadan qidiramiz
        ProfileEntity profileEntity = profileRepository.findByPhoneAndVisibleIsTrue(dto.getPhone());

        // 2. Foydalanuvchi topilmasa yoki bloklangan bo'lsa xato beramiz
        if (profileEntity == null || profileEntity.getStatus().equals(GeneralStatus.BLOCKED)) {
            throw new ItemNotFoundException("Profile Not Found");
        }

        // 3. PAROLNI SOLISHTIRAMIZ
        if (!passwordEncoder.matches(dto.getPassword(), profileEntity.getPassword())) {
            throw new AppBadRequestException("Phone or Password incorrect");
        }

        // 4. Profil ma'lumotlarini DTO ga o'tkazamiz
        ProfileResponseDTO responseDTO = ProfileResponseDTO.toDTO(profileEntity);

        // 5. JWT TOKEN YARATISH (JwtUtil dan foydalanib)
        String token = JwtUtil.encode(
                profileEntity.getId(),
                profileEntity.getPhone(),
                profileEntity.getRole().name() // Rolni String ko'rinishida yuboramiz
        );
        responseDTO.setToken(token); // <--- Tokenni DTO ga joylaymiz
        return responseDTO;
    }
}
