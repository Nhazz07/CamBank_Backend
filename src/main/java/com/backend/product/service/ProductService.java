package com.backend.product.service;

import com.backend.product.dto.request.CreateProductRequest;
import com.backend.product.dto.response.CurrencyResponse;
import com.backend.product.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(CreateProductRequest request);
    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(Long productId);
    List<CurrencyResponse> getActiveCurrencies();
}
