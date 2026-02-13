package com.mbs.api.service;

import com.mbs.api.dto.request.CategoryRequestDTO;
import com.mbs.api.dto.responce.CategoryResponseDTO;
import com.mbs.api.entity.CategoryEntity;
import com.mbs.api.exp.AppBadRequestException;
import com.mbs.api.exp.ItemNotFoundException;
import com.mbs.api.repository.CategoryRepository;
import com.mbs.api.validation.CategoryValidation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryService {
    private final CategoryRepository repository;

    private final ProductService pService;
    public CategoryResponseDTO create(CategoryRequestDTO dto) {
        CategoryValidation.isValid(dto);

        if (repository.getByNameAndVisibleIsTrue(dto.getName())!=null){
            throw new AppBadRequestException("Category with this name already exists");
        }
        CategoryEntity entity = new CategoryEntity();
        entity.setName(dto.getName());


        return CategoryResponseDTO.toDTO(repository.save(entity));
    }

    public CategoryResponseDTO update(String id, CategoryRequestDTO dto) {
        CategoryValidation.isValid(dto);

        if (repository.getByNameAndVisibleIsTrue(dto.getName())!=null){
            throw new AppBadRequestException("Category with this name already exists");
        }

        CategoryEntity entity = repository.findByIdAndVisibleIsTrue(id);

        if (entity == null) {
            log.error("Category entity with id {} not found", id);
            throw new ItemNotFoundException("Category not found");
        }
        entity.setName(dto.getName());
        return CategoryResponseDTO.toDTO(repository.save(entity));
    }

    public boolean delete(String id) {
        CategoryEntity entity = repository.findByIdAndVisibleIsTrue(id);
        if (entity == null) {
            log.error("Category entity with id {} not found", id);
            throw new ItemNotFoundException("Category not found");
        }
        if (pService.getProductByCategoryId(id)!=null) throw new AppBadRequestException("Product with this CategoryId");
        log.warn("Category with id {} has not been deleted because of Product", id);
        repository.updateStatus(id, false);
        return true;
    }

    public CategoryResponseDTO getById(String id) {
        CategoryEntity entity = repository.findByIdAndVisibleIsTrue(id);
        if (entity == null) {
            log.error("Category entity with id {} not found", id);
            throw new ItemNotFoundException("Category not found");
        }
        return CategoryResponseDTO.toDTO(entity);
    }

    public List<CategoryResponseDTO> getAll() {
        return repository.getAllByVisibleIsTrue().stream().map(CategoryResponseDTO::toDTO).toList();
    }
}
