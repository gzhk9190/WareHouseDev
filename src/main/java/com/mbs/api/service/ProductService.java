package com.mbs.api.service;

import com.mbs.api.dto.request.ProductRequestDTO;
import com.mbs.api.dto.request.filter.ProductFilterRequestDTO;
import com.mbs.api.dto.responce.ApiResponse;
import com.mbs.api.dto.responce.ProductResponseDTO;
import com.mbs.api.entity.ProductEntity;
import com.mbs.api.exp.AppBadRequestException;
import com.mbs.api.exp.ItemNotFoundException;
import com.mbs.api.repository.ProductRepository;
import com.mbs.api.validation.ProductValidation;
import jakarta.persistence.criteria.Predicate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
@Service
@Slf4j
public class ProductService {
    private final ProductRepository repository;
    private final SupplierService supplierService;
    private final CategoryService categoryService;

    // @RequiredArgsConstructor o'rniga qo'lda konstruktor yozamiz
    public ProductService(ProductRepository repository,
                          @Lazy SupplierService supplierService,
                          @Lazy CategoryService categoryService) {
        this.repository = repository;
        this.supplierService = supplierService;
        this.categoryService = categoryService;
    }

    // ... qolgan metodlar o'zgarishsiz qoladi ...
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

    public Page<ProductResponseDTO> pagination(Pageable pageRequest) {
        return repository.findAllByVisibleIsTrue(pageRequest).map(ProductResponseDTO::toDTO);
    }

    public ApiResponse<Page<ProductResponseDTO>> filter(ProductFilterRequestDTO dto, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Specification<ProductEntity> specification = ((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // 1. Faqat ko'rinadiganlarini olish
            predicates.add(cb.equal(root.get("visible"), true));
            query.distinct(true);

            // 2. Ism bo'yicha qidiruv (LIKE)
            if (Objects.nonNull(dto.getName())) {
                String pattern = "%" + dto.getName().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("name")), pattern));
            }

            // 3. CategoryId bo'yicha qidiruv (EQUAL)
            if (Objects.nonNull(dto.getCategoryId())) {
                predicates.add(cb.equal(root.get("categoryId"), dto.getCategoryId()));
            }

            // 4. SupplierId bo'yicha qidiruv (EQUAL)
            if (Objects.nonNull(dto.getSupplierId())) {
                predicates.add(cb.equal(root.get("supplierId"), dto.getSupplierId()));
            }

            // 5. Narx oralig'i bo'yicha qidiruv (>= va <=)
            if (Objects.nonNull(dto.getPriceFrom())) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), dto.getPriceFrom()));
            }
            if (Objects.nonNull(dto.getPriceTo())) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), dto.getPriceTo()));
            }

            // 6. Miqdor oralig'i bo'yicha qidiruv (>= va <=)
            if (Objects.nonNull(dto.getQuantityFrom())) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("quantity"), dto.getQuantityFrom()));
            }
            if (Objects.nonNull(dto.getQuantityTo())) {
                predicates.add(cb.lessThanOrEqualTo(root.get("quantity"), dto.getQuantityTo()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        });

        // Repository metodini ProductEntity turiga o'zgartiring
        Page<ProductEntity> list = repository.findAllByVisibleIsTrue(specification, pageable);

        // DTO turini ProductResponseDTO ga o'zgartiring
        return ApiResponse.success(list.map(ProductResponseDTO::toDTO));
    }

    public ProductEntity getProductByCategoryId(String id) {
        return  repository.findByCategoryIdAndVisibleIsTrue(id);
    }

    public ProductEntity getProductBySupplierId(String id) {
        return repository.findBySupplierIdAndVisibleIsTrue(id);
    }
}
