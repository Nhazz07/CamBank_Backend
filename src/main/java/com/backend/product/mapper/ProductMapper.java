package com.backend.product.mapper;

import com.backend.product.dto.request.CreateProductRequest;
import com.backend.product.dto.response.CurrencyResponse;
import com.backend.product.dto.response.ProductResponse;
import com.backend.product.entity.AccountProduct;
import com.backend.product.entity.Currency;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public CurrencyResponse toCurrencyResponse(Currency currency){
        return new CurrencyResponse(
                currency.getCurrencyCode(),
                currency.getCurrencyName(),
                currency.getSymbol(),
                currency.getDecimalPlaces(),
                currency.isActive()
        );
    }

    public AccountProduct toEntity(CreateProductRequest request, Currency currency){
        return AccountProduct.builder()
                .productCode(request.productCode().trim().toUpperCase())
                .productName(request.productName().trim())
                .productType(request.productType())
                .currency(currency)
                .minimumOpeningDeposit(request.minimumOpeningDeposit())
                .interestRate(request.interestRate())
                .status("ACTIVE")
                .build();
    }

    public ProductResponse toResponse(AccountProduct product){
        return new ProductResponse(
                product.getProductId(),
                product.getProductCode(),
                product.getProductName(),
                product.getProductType(),
                product.getCurrency().getCurrencyCode(),
                product.getMinimumOpeningDeposit(),
                product.getInterestRate(),
                product.getStatus(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}
