package com.formos.test;

import java.math.BigDecimal;

/**
 * @author saira
 */
public enum QuantityFruitEnum {
    STRAWBERRY("STRAWBERRY", new BigDecimal("1.00")), BANANA("BANANA",new BigDecimal("1.20")), MANGO("MANGO", new BigDecimal("1.40"));
    private String name;
    private BigDecimal quantity;//quantity per 1 milliliter of blended

    QuantityFruitEnum(String name, BigDecimal quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }
}
