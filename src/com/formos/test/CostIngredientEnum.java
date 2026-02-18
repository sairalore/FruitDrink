package com.formos.test;

import java.math.BigDecimal;

/**
 * @author saira
 */
public enum CostIngredientEnum {
    STRAWBERRY("STRAWBERRY", MeasurementUnitEnum.GRAM.getName(),new BigDecimal("1.00"))
    , BANANA("BANANA", MeasurementUnitEnum.GRAM.getName(),new BigDecimal("1.20"))
    , MANGO("MANGO", MeasurementUnitEnum.GRAM.getName(), new BigDecimal("1.40"))
    , ICE("ICE", MeasurementUnitEnum.MILLILITER.getName(), new BigDecimal("0.30"))
    , MILK("MILK", MeasurementUnitEnum.MILLILITER.getName(), new BigDecimal("0.20"))
    , SUGAR("SUGAR", MeasurementUnitEnum.GRAM.getName(), new BigDecimal("0.08"))
    , FRUIT("FRUIT", MeasurementUnitEnum.MILLILITER.getName(), new BigDecimal("0.25"));

    private String name;
    private String unit;
    private BigDecimal costPerUnit;

    CostIngredientEnum(String name, String unit, BigDecimal costPerUnit) {
        this.name = name;
        this.unit = unit;
        this.costPerUnit = costPerUnit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
}
