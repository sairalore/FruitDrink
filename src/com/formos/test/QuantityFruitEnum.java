package com.formos.test;

/**
 * @author saira
 */
public enum QuantityFruitEnum {
    STRAWBERRY("STRAWBERRY", 1.0), BANANA("BANANA",1.2), MANGO("MANGO", 1.4);
    private String name;
    private Double quantity;//quantity per 1 milliliter of blended

    QuantityFruitEnum(String name, Double quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }
}
