package com.formos.test;

import java.math.BigDecimal;

/**
 * @author saira
 */
public class Ingredient {
    private String name;
    private Integer quantity;
    private String unit;
    private BigDecimal costPerUnit;
    private Double warningQuantity;
    private Double neededQuantity;

    public Ingredient(String name, Integer quantity, String unit, BigDecimal costPerUnit ) {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit ;
        this.costPerUnit = costPerUnit;
    }
    public Ingredient(String name, String unit, BigDecimal costPerUnit ) {
        this.name = name;
        this.unit = unit ;
        this.costPerUnit = costPerUnit;
    }


}
