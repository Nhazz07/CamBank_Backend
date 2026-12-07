package com.backend.product.controller;

import com.backend.common.response.ApiResponse;
import com.backend.product.dto.request.CreateProductRequest;
import com.backend.product.dto.response.CurrencyResponse;
import com.backend.product.dto.response.ProductResponse;
import com.backend.product.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    @PreAuthorize(("hasRole('ADMIN')"))
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@Valid @RequestBody CreateProductRequest request){
        ProductResponse productResponse = productService.createProduct(request);

        ApiResponse<ProductResponse> response = new ApiResponse<>(
                true,
                "Product Created successfully",
                productResponse
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/products")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getALlProduct(){
        List<ProductResponse> productResponses = productService.getAllProducts();

        ApiResponse<List<ProductResponse>> responses = new ApiResponse<>(
                true,
                "All product retrieved successfully",
                productResponses
        );
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(@PathVariable @Positive Long productId){
        ProductResponse productResponse = productService.getProductById(productId);

        ApiResponse<ProductResponse> response = new ApiResponse<>(
                true,
                "Product retrieved successfully",
                productResponse
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/currencies")
    public ResponseEntity<ApiResponse<List<CurrencyResponse>>> getActivesCurrencies(){
        List<CurrencyResponse> currencyResponses = productService.getActiveCurrencies();

        ApiResponse<List<CurrencyResponse>> response = new ApiResponse<>(
                true,
                "Active currencies retrieved successfully",
                currencyResponses
        );
        return ResponseEntity.ok(response);
    }
}

