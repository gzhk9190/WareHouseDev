package com.mbs.api.service;

import com.mbs.api.dto.request.ProductRequestDTO;
import com.mbs.api.dto.request.SupplierRequestDTO;
import com.mbs.api.dto.responce.SupplierResponseDTO;
import com.mbs.api.entity.SupplierEntity;
import com.mbs.api.exp.AppBadRequestException;
import com.mbs.api.exp.ItemNotFoundException;
import com.mbs.api.repository.ProductRepository;
import com.mbs.api.repository.SupplierRepository;
import com.mbs.api.validation.SupplierValidation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SupplierService {
    private final SupplierRepository repository;

    private final ProductService productService;
    public SupplierResponseDTO create(SupplierRequestDTO dto) {
        SupplierValidation.isValid(dto);

        SupplierEntity entity = new SupplierEntity();
        entity.setName(dto.getName());


        return SupplierResponseDTO.toDTO(repository.save(entity));
    }

    public SupplierResponseDTO update(String id, SupplierRequestDTO dto) {
        SupplierValidation.isValid(dto);

        SupplierEntity entity = repository.findByIdAndVisibleIsTrue(id);

        if (entity == null) {
            log.error("Supplier entity with id {} not found", id);
            throw new ItemNotFoundException("Supplier not found");
        }
        entity.setName(dto.getName());
        return SupplierResponseDTO.toDTO(repository.save(entity));
    }

    public boolean delete(String id) {
        SupplierEntity entity = repository.findByIdAndVisibleIsTrue(id);
        if (entity == null) {
            log.error("Supplier entity with id {} not found", id);
            throw new ItemNotFoundException("Supplier not found");
        }
        if (productService.getProductBySupplierId(id)!=null)throw new AppBadRequestException("Product with this SupplierId exists. Supplier can't be deleted");
        repository.updateStatus(id, false);
        return true;
    }

    public SupplierResponseDTO getById(String id) {
        SupplierEntity entity = repository.findByIdAndVisibleIsTrue(id);
        if (entity == null) {
            log.error("Supplier entity with id {} not found", id);
            throw new ItemNotFoundException("Supplier not found");
        }
        return SupplierResponseDTO.toDTO(entity);
    }

    public List<SupplierResponseDTO> getAll() {
        return repository.getAllByVisibleIsTrue().stream().map(SupplierResponseDTO::toDTO).toList();
    }
}
