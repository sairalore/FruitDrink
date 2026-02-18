package com.formos.test;

import java.math.BigDecimal;

/**
 * @author saira
 */
public enum QuantityIngredientEnum {
    FRUIT("FRUIT", new BigDecimal("0.50"))
    ,ICE("ICE", new BigDecimal("0.30")),MILK("MILK", new BigDecimal("0.20")), SUGAR("SUGAR", new BigDecimal("0.08"));

    private String name;
    private BigDecimal quantityPerMl;//quantity per 1 milliliter of juice

    QuantityIngredientEnum(String name, BigDecimal quantityPerMl) {
        this.name = name;
        this.quantityPerMl = quantityPerMl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getQuantityPerMl() {
        return quantityPerMl;
    }

    public void setQuantityPerMl(BigDecimal quantityPerMl) {
        this.quantityPerMl = quantityPerMl;
    }
}
