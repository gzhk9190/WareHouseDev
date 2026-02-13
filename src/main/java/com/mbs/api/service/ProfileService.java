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

            predicates.add(cb.equal(root.get("visible"), true));
            query.distinct(true);

            if (Objects.nonNull(dto.getTitle())) {
                String pattern = "%" + dto.getTitle().toLowerCase() + "%";
                Predicate name = cb.like(cb.lower(root.get("name")), pattern);
                Predicate surname = cb.like(cb.lower(root.get("surname")), pattern);

                predicates.add(cb.or(name, surname));
            }
            log.warn("Qoganini qilishni bilmiman");
            return cb.and(predicates.toArray(new Predicate[0]));
        });

        Page<ProfileEntity> list = repository.findAllByVisibleIsTrue(specification, pageable);

        return ApiResponse.success(list.map(ProfileResponseDTO::toDTO));
    }
}
