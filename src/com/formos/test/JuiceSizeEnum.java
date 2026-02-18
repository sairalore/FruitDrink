package com.formos.test;

import java.math.BigDecimal;

/**
 * @author saira
 */public enum JuiceSizeEnum {
     SMALL("SMALL", MeasurementUnitEnum.MILLILITER.getName(), new BigDecimal("100.00"))
     , MEDIUM("MEDIUM",MeasurementUnitEnum.MILLILITER.getName(),  new BigDecimal("300.0"))
     , LARGE("LARGE",MeasurementUnitEnum.MILLILITER.getName(), new BigDecimal("500.0"));
     private String name ;
     private String unit;
     private BigDecimal quantity; //quantity por unit

     JuiceSizeEnum(String name, String unit, BigDecimal quantity) {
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

     public BigDecimal getQuantity() {
          return quantity;
     }

     public void setQuantity(BigDecimal quantity) {
          this.quantity = quantity;
     }
}
