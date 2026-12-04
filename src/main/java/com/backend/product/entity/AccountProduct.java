package com.backend.product.entity;

import com.backend.common.entity.CreatableEntity;
import com.backend.product.enums.ProductType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "account_products")
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class AccountProduct extends CreatableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long productId;

    @Column(name = "product_code", length = 30, nullable = false, unique = true)
    private String productCode;

    @Column(name = "product_name", length = 100, nullable = false)
    private String productName;

    @Column(name = "product_type", nullable = false)
    private ProductType productType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "currency_code", columnDefinition = "CHAR(3)", nullable = false)
    private Currency currency;

    @Builder.Default
    @Column(name = "minimum_opening_deposit", precision = 8, scale = 6, nullable = false)
    private BigDecimal minimumOpeningDeposit = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "interest_rate", precision = 8, scale = 6, nullable = false)
    private BigDecimal interestRate = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "status", length = 20, nullable = false)
    private String status = "ACTIVE";

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(!(o instanceof AccountProduct that)) return false;
        return productId != null && Objects.equals(productId, that.productId);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
