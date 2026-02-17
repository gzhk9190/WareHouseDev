package com.mbs.api.service;


import com.mbs.api.dto.request.ProfileRequestDTO;
import com.mbs.api.dto.request.filter.ProfileFilterRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.ProfileResponseDTO;
import com.mbs.api.entity.ProfileEntity;
import com.mbs.api.exp.AppBadRequestException;
import com.mbs.api.repository.ProfileRepository;
import com.mbs.api.validation.ProfileValidation;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProfileService {
    private final ProfileRepository repository;

    public ProfileResponseDTO create(ProfileRequestDTO dto) {

        if (repository.findByPhoneAndVisibleIsTrue(dto.getPhone())!=null){
            throw new AppBadRequestException("Profile with this Phone already exists");
        }
        ProfileValidation.isValid(dto);
        ProfileEntity entity = new ProfileEntity();
        entity.setName(dto.getName());
        entity.setSurname(dto.getSurname());
        entity.setPassword(dto.getPassword());
        entity.setRole(dto.getRole());
        entity.setPhone(dto.getPhone());
        entity.setStatus(dto.getStatus());
        return ProfileResponseDTO.toDTO(repository.save(entity));
    }

    public Page<ProfileResponseDTO> pagination(Pageable pageRequest) {
        return repository.findAllByVisibleIsTrue(pageRequest).map(ProfileResponseDTO::toDTO);
    }

    public ApiResponse<Page<ProfileResponseDTO>> filter(ProfileFilterRequestDTO dto, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Specification<ProfileEntity> specification = ((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // 1. Faqat ko'rinadiganlarini olish (visible = true)
            predicates.add(cb.equal(root.get("visible"), true));
            query.distinct(true);

            // 2. Ism yoki Familiya bo'yicha qidiruv (dto.getTitle() dan foydalanib)
            if (Objects.nonNull(dto.getTitle()) && !dto.getTitle().isBlank()) {
                String pattern = "%" + dto.getTitle().toLowerCase() + "%";
                Predicate name = cb.like(cb.lower(root.get("name")), pattern);
                Predicate surname = cb.like(cb.lower(root.get("surname")), pattern);
                predicates.add(cb.or(name, surname));
            }

            // 3. Telefon raqami bo'yicha aniq qidiruv
            if (Objects.nonNull(dto.getPhone()) && !dto.getPhone().isBlank()) {
                predicates.add(cb.equal(root.get("phone"), dto.getPhone()));
            }

            // 4. Rol bo'yicha qidiruv
            if (Objects.nonNull(dto.getRole())) {
                predicates.add(cb.equal(root.get("role"), dto.getRole()));
            }

            // 5. Yaratilgan vaqt oralig'i (created_date_from)
            if (Objects.nonNull(dto.getCreated_date_from())) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("createdDate"), dto.getCreated_date_from()));
            }

            // 6. Yaratilgan vaqt oralig'i (created_date_to)
            if (Objects.nonNull(dto.getCreated_date_to())) {
                predicates.add(cb.lessThanOrEqualTo(root.get("createdDate"), dto.getCreated_date_to()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        });

        // Repository da findAll(specification, pageable) ishlatamiz
        Page<ProfileEntity> list = repository.findAll(specification, pageable);

        return ApiResponse.success(list.map(ProfileResponseDTO::toDTO));
    }
}
