package com.variphx.resource_server.entities;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "product_prices")
@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductPrice {
    @EmbeddedId
    ProductPriceId id;
    @Column(name = "price")
    private Double price;

    @MapsId("productId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;
    @MapsId("currencyId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "currency_id")
    private Currency currency;

    public String toString() {
        return String.format("ProductPrice(price=%f, currency=%s)", this.price, this.currency.getName());
    }
}