package com.formos.test;

import java.math.BigDecimal;

/**
 * @author saira
 */
public enum QuantityIngredientEnum {
    FRUIT("FRUIT", 0.5)
    ,ICE("ICE", 0.3),MILK("MILK",0.2), SUGAR("SUGAR",0.08);

    private String name;
    private Double quantityPerMl;//quantity per 1 milliliter of juice

    QuantityIngredientEnum(String name, Double quantityPerMl) {
        this.name = name;
        this.quantityPerMl = quantityPerMl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getQuantityPerMl() {
        return quantityPerMl;
    }

    public void setQuantityPerMl(Double quantityPerMl) {
        this.quantityPerMl = quantityPerMl;
    }
}
