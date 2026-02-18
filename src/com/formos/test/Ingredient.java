package com.formos.test;

import java.math.BigDecimal;

/**
 * @author saira
 */
public class Ingredient {
    private String name;
    private BigDecimal quantity;
    private String unit;
    private BigDecimal costPerUnit;


    public Ingredient(String name, BigDecimal quantity, String unit, BigDecimal costPerUnit) {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit ;
        this.costPerUnit = costPerUnit;
    }
    public void reduceQuantity(BigDecimal amount) {
        this.quantity =  this.quantity.subtract(amount);
    }

    public boolean hasEnough(BigDecimal amount) {
        return this.quantity.compareTo(amount) >= 0;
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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getCostPerUnit() {
        return costPerUnit;
    }

    public void setCostPerUnit(BigDecimal costPerUnit) {
        this.costPerUnit = costPerUnit;
    }

    @Override
    public String toString() {
        return "Ingredient{" +
                "name='" + name + '\'' +
                ", quantity=" + quantity +
                ", unit='" + unit + '\'' +
                ", costPerUnit=" + costPerUnit +
                '}';
    }
}
