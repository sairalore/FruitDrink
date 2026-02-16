package com.formos.test;

import java.math.BigDecimal;

/**
 * @author saira
 */
public enum CostIngredientEnum {
    STRAWBERRY("STRAWBERRY", MeasurementUnitEnum.GRAM.getName(),new BigDecimal(1.0))
    , BANANA("BANANA", MeasurementUnitEnum.GRAM.getName(),new BigDecimal(1.2))
    , MANGO("MANGO", MeasurementUnitEnum.GRAM.getName(), new BigDecimal(1.4))
    , ICE("ICE", MeasurementUnitEnum.MILLILITER.getName(), new BigDecimal(0.3))
    , MILK("MILK", MeasurementUnitEnum.MILLILITER.getName(), new BigDecimal(0.2))
    , SUGAR("SUGAR", MeasurementUnitEnum.GRAM.getName(), new BigDecimal(0.08))
    , FRUIT("FRUIT", MeasurementUnitEnum.MILLILITER.getName(), new BigDecimal(0.25));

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
