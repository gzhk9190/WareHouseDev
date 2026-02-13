package com.mbs.api.service;

import com.mbs.api.dto.request.auth.RegistrationRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.ProfileResponseDTO;
import com.mbs.api.entity.ProfileEntity;
import com.mbs.api.enums.GeneralStatus;
import com.mbs.api.enums.ProfileRole;
import com.mbs.api.exp.*;
import com.mbs.api.repository.ProfileRepository;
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
    private PasswordEncoder passwordEncoder;
    @Autowired
    private ProfileRepository profileRepository;

    private Random random;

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

    public ProfileResponseDTO login(RegistrationRequestDTO dto) {
        String pswd = passwordEncoder.encode(dto.getPassword());
        ProfileEntity profileEntity = profileRepository.findByPhoneAndPasswordAndVisibleIsTrue(dto.getPhone(), pswd);
        if (profileEntity == null || profileEntity.getStatus().equals(GeneralStatus.BLOCKED)) {
            throw new ItemNotFoundException("Profile Not Found");
        }
        return ProfileResponseDTO.toDTO(profileEntity);
    }
}
