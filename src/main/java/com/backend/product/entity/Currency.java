package com.backend.product.entity;

import com.backend.common.entity.CreatableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.Objects;

@Entity
@Table(name = "currencies")
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Currency extends CreatableEntity {

    @Id
    @Column(name = "currency_code", length = 3, columnDefinition = "CHAR(3)", nullable = false)
    private String currencyCode;

    @Column(name = "currency_name", length = 50, nullable = false)
    private String currencyName;

    @Column(name = "symbol", length = 10, nullable = false)
    private String symbol;

    @Builder.Default
    @Column(name = "decimal_places", nullable = false)
    private Integer decimalPlaces = 2;

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Currency that)) return false;
        return currencyCode != null && Objects.equals(currencyCode, that.currencyCode);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
