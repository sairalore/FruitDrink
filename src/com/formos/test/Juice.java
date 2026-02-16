package com.formos.test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author saira
 */
public class Juice {
    private List<Ingredient> ingredientes;
    private JuiceSizeEnum size = JuiceSizeEnum.SMALL;
    private int cantidad;
    private BigDecimal precio;

    public void prepare (){

    }
    private Map<String, Double> calculateRequirements(JuiceSizeEnum size, List<QuantityFruitEnum> fruits) {
        if(fruits == null || fruits.isEmpty()) throw new RuntimeException("There must be a flavor");
        if(size == null ) throw new RuntimeException("There must be a size");
        Map<String, Double> required = new HashMap<>();
        Double quantityBlender = size.getQuantity() * QuantityIngredientEnum.FRUIT.getQuantityPerMl();//blender necessary
        Double quantityFruit = 0.0; //fruit necessary

        for(QuantityFruitEnum fruit: fruits){
            quantityFruit = quantityFruit + fruit.getQuantity();
        }

        quantityFruit = quantityBlender * quantityFruit;
        required.put(QuantityIngredientEnum.FRUIT.name(),quantityFruit);
        required.put(QuantityIngredientEnum.ICE.name(), QuantityIngredientEnum.ICE.getQuantityPerMl() * size.getQuantity());
        required.put(QuantityIngredientEnum.MILK.name(), QuantityIngredientEnum.MILK.getQuantityPerMl() * size.getQuantity());
        required.put(QuantityIngredientEnum.SUGAR.name(), QuantityIngredientEnum.SUGAR.getQuantityPerMl() * size.getQuantity());

        return required;
    }

    public void sellJuice(JuiceSizeEnum size, List<Ingredient> ingredientes){

        Double quantity = size.getQuantity();
        Map<String, Double> required = new HashMap<>();
        required.put(QuantityIngredientEnum.ICE.getName(), QuantityIngredientEnum.ICE.getQuantityPerMl());
    }

}
