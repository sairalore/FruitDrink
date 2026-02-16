package com.formos.test;

/**
 * @author saira
 */public enum JuiceSizeEnum {
     SMALL("SMALL", MeasurementUnitEnum.MILLILITER.getName(), 100.0), MEDIUM("MEDIUM",MeasurementUnitEnum.MILLILITER.getName(),  300.0), LARGE("LARGE",MeasurementUnitEnum.MILLILITER.getName(), 500.0);
     private String name ;
     private String unit;
     private Double quantity; //quantity por unit

     JuiceSizeEnum(String name, String unit, Double quantity) {
          this.name = name;
          this.unit = unit;
          this.quantity = quantity;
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

     public Double getQuantity() {
          return quantity;
     }

     public void setQuantity(Double quantity) {
          this.quantity = quantity;
     }
}
