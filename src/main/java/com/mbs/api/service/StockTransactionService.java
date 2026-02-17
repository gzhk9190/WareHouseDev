package com.mbs.api.service;

import com.mbs.api.config.details.EntityDetails;
import com.mbs.api.dto.request.StockTransactionRequestDTO;
import com.mbs.api.dto.responce.StockTransactionResponseDTO;
import com.mbs.api.entity.StockTransactionEntity;
import com.mbs.api.enums.StockType;
import com.mbs.api.exp.ItemNotFoundException;
import com.mbs.api.repository.StockTransactionRepository;
import com.mbs.api.validation.StockValidation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StockTransactionService {
    private final StockTransactionRepository stockTransactionRepository;

    private final ProductService productService;

    public StockTransactionResponseDTO in(StockTransactionRequestDTO req) {
        StockValidation.isValid(req);
        if (productService.getById(req.getProductId()) == null) {
            log.error("Product not found");
            throw new ItemNotFoundException("Product not found");
        }
        StockTransactionEntity input = new StockTransactionEntity();
        input.setProductId(req.getProductId());
        input.setQuantity(req.getQuantity());
        input.setStockType(StockType.IN);
        input.setCreatedBy(EntityDetails.getId());
        return StockTransactionResponseDTO.toDTO(stockTransactionRepository.save(input));
    }

    public StockTransactionResponseDTO out(StockTransactionRequestDTO req) {
        StockValidation.isValid(req);
        if (productService.getById(req.getProductId()) == null) {
            log.error("Product not found");
            throw new ItemNotFoundException("Product not found");
        }
        StockTransactionEntity output = new StockTransactionEntity();
        output.setProductId(req.getProductId());
        output.setQuantity(req.getQuantity());
        output.setStockType(StockType.OUT);
        output.setCreatedBy(EntityDetails.getId());
        return StockTransactionResponseDTO.toDTO(stockTransactionRepository.save(output));
    }

    public List<StockTransactionResponseDTO> his() {
        return stockTransactionRepository.getAllByVisibleIsTrue().stream().map(StockTransactionResponseDTO::toDTO).toList();
    }
}
