package com.mbs.api.repository;

import com.mbs.api.entity.ProfileEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<ProfileEntity, String> {

    ProfileEntity findByPhoneAndVisibleIsTrue(String username);

    ProfileEntity findByPhoneAndPasswordAndVisibleIsTrue(String phone, String password);

    Page<ProfileEntity> findAllByVisibleIsTrue(Pageable pageable);

    Page<ProfileEntity> findAllByVisibleIsTrue(Specification<ProfileEntity> specification, Pageable pageable);

    Page<ProfileEntity> findAll(Specification<ProfileEntity> specification, Pageable pageable);
}