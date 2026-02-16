package com.formos.test;

/**
 * @author saira
 */
public enum MeasurementUnitEnum {
    MILLILITER("ml"), GRAM("gr");
    private String name;

    MeasurementUnitEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
