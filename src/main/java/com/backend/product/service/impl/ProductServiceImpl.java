package com.backend.product.service.impl;

import com.backend.common.exception.DuplicateResourceException;
import com.backend.common.exception.ResourceNotFoundException;
import com.backend.product.dto.request.CreateProductRequest;
import com.backend.product.dto.response.CurrencyResponse;
import com.backend.product.dto.response.ProductResponse;
import com.backend.product.entity.AccountProduct;
import com.backend.product.entity.Currency;
import com.backend.product.mapper.ProductMapper;
import com.backend.product.repository.AccountProductRepository;
import com.backend.product.repository.CurrencyRepository;
import com.backend.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final AccountProductRepository productRepository;
    private final CurrencyRepository currencyRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional(readOnly = true)
    public ProductResponse createProduct(CreateProductRequest request) {
        String normalizedCode = request.productCode().trim().toUpperCase();
        if(productRepository.existsByProductCode(normalizedCode)){
            throw new DuplicateResourceException("Product code already exists: " + normalizedCode);
        }

        String normalizedCurrency = request.currencyCode().trim().toUpperCase();
        Currency currency = currencyRepository.findById(normalizedCurrency)
                .orElseThrow(() -> new ResourceNotFoundException("Currency not found: " + normalizedCurrency));
        if (!currency.isActive()){
            throw new IllegalArgumentException("Currency is inactive: " + normalizedCurrency);
        }
        AccountProduct saved = productRepository.save(productMapper.toEntity(request,currency));
        return productMapper.toResponse(saved);
    }


    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long productId) {
        AccountProduct product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Account product bot found with id: " + productId));
        return productMapper.toResponse(product);
    }


    @Override
    @Transactional(readOnly = true)
    public List<CurrencyResponse> getActiveCurrencies() {
        return currencyRepository.findByActiveTrue().stream()
                .map(productMapper::toCurrencyResponse)
                .toList();
    }
}
