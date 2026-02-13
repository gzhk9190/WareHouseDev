package com.mbs.api.service;

import com.mbs.api.dto.request.ProductRequestDTO;
import com.mbs.api.dto.request.filter.ProductFilterRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.ProductResponseDTO;
import com.mbs.api.dto.responce.ProfileResponseDTO;
import com.mbs.api.entity.ProductEntity;
import com.mbs.api.entity.ProfileEntity;
import com.mbs.api.exp.AppBadRequestException;
import com.mbs.api.exp.ItemNotFoundException;
import com.mbs.api.repository.ProductRepository;
import com.mbs.api.validation.ProductValidation;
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
public class ProductService {
    private final ProductRepository repository;

    private final SupplierService supplierService;

    private final CategoryService categoryService;

    public ProductResponseDTO create(ProductRequestDTO dto) {
        ProductValidation.isValid(dto);

        if (supplierService.getById(dto.getSupplierId()) == null) {
            log.error("Supplier not found|ID:" + dto.getSupplierId());
            throw new AppBadRequestException("Supplier not found");
        }

        if (categoryService.getById(dto.getCategoryId()) == null) {
            log.error("Category not found|ID:" + dto.getSupplierId());
            throw new AppBadRequestException("Category not found");
        }
        ProductEntity entity = new ProductEntity();
        entity.setName(dto.getName());
        entity.setCategoryId(dto.getCategoryId());
        entity.setSupplierId(dto.getSupplierId());
        entity.setPrice(dto.getPrice());
        entity.setQuantity(dto.getQuantity());

        return ProductResponseDTO.toDTO(repository.save(entity));
    }

    public ProductResponseDTO update(String id, ProductRequestDTO dto) {
        ProductValidation.isValid(dto);

        if (supplierService.getById(dto.getSupplierId()) == null) {
            log.error("Supplier not found|ID:" + dto.getSupplierId());
            throw new AppBadRequestException("Supplier not found");
        }

        if (categoryService.getById(dto.getCategoryId()) == null) {
            log.error("Category not found|ID:" + dto.getSupplierId());
            throw new AppBadRequestException("Category not found");
        }
        ProductEntity entity = repository.findByIdAndVisibleIsTrue(id);
        entity.setName(dto.getName());
        entity.setCategoryId(dto.getCategoryId());
        entity.setSupplierId(dto.getSupplierId());
        entity.setPrice(dto.getPrice());
        entity.setQuantity(dto.getQuantity());

        return ProductResponseDTO.toDTO(repository.save(entity));
    }

    public boolean delete(String id) {
        ProductEntity entity = repository.findByIdAndVisibleIsTrue(id);
        if (entity == null) {
            log.error("Category entity with id {} not found", id);
            throw new ItemNotFoundException("Category not found");
        }
        repository.updateStatus(id, false);
        return true;
    }

    public ProductResponseDTO getById(String id) {
        ProductEntity entity = repository.findByIdAndVisibleIsTrue(id);
        if (entity == null) {
            log.error("Product with id {} not found", id);
            throw new ItemNotFoundException("Product not found");
        }
        return ProductResponseDTO.toDTO(entity);
    }

    public List<ProductResponseDTO> getAll() {
        return repository.getAllByVisibleIsTrue().stream().map(ProductResponseDTO::toDTO).toList();
    }

    public Page<ProfileResponseDTO> pagination(Pageable pageRequest) {
        return repository.findAllByVisibleIsTrue(pageRequest).map(ProfileResponseDTO::toDTO);
    }

    public ApiResponse<Page<ProfileResponseDTO>> filter(ProductFilterRequestDTO dto, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Specification<ProfileEntity> specification = ((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("visible"), true));
            query.distinct(true);

            if (Objects.nonNull(dto.getName())) {
                String pattern = "%" + dto.getName().toLowerCase() + "%";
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

    public ProductEntity getProductByCategoryId(String id) {
        return  repository.findByCategoryIdAndVisibleIsTrue(id);
    }

    public ProductEntity getProductBySupplierId(String id) {
        return repository.findBySupplierIdAndVisibleIsTrue(id);
    }
}
