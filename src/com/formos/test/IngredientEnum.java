package com.formos.test;

import java.math.BigDecimal;

/**
 * @author saira
 */
public enum IngredientEnum {
    STRAWBERRY("STRAWBERRY")
    ,BANANA("BANANA")
    ,MANGO("MANGO")
    ,ICE("ICE")
    ,MILK("CONDENSED MILK")
    ,SUGAR("SUGAR")
    ,FRUIT("FRUIT");
    private String name;

    IngredientEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
