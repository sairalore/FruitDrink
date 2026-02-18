package com.formos.test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author saira
 */
public class Inventory {
    private final Map<String, Ingredient> stock = new HashMap<>();


    public Inventory(){
        ingredientAdding();
    }

    //1.   Hard code the vendor’s starting inventory of ingredients
    private Map<String, Ingredient> ingredientAdding(){
        Map<String, Ingredient> stock = new HashMap<>();
        this.stock.put(IngredientEnum.ICE.getName(), new Ingredient(IngredientEnum.ICE.getName(), new BigDecimal("5000.0"), CostIngredientEnum.ICE.getUnit(), CostIngredientEnum.ICE.getCostPerUnit()));
        this.stock.put(IngredientEnum.MILK.getName(), new Ingredient(IngredientEnum.MILK.getName(), new BigDecimal("2000.0"), CostIngredientEnum.MILK.getUnit(), CostIngredientEnum.MILK.getCostPerUnit()));
        this.stock.put(IngredientEnum.SUGAR.getName(), new Ingredient(IngredientEnum.SUGAR.getName(), new BigDecimal("1000.0"), CostIngredientEnum.SUGAR.getUnit(), CostIngredientEnum.SUGAR.getCostPerUnit()));
        this.stock.put(IngredientEnum.STRAWBERRY.getName(), new Ingredient(IngredientEnum.STRAWBERRY.getName(), new BigDecimal("750.0"), CostIngredientEnum.STRAWBERRY.getUnit(), CostIngredientEnum.STRAWBERRY.getCostPerUnit()));
        this.stock.put(IngredientEnum.BANANA.getName(), new Ingredient(IngredientEnum.BANANA.getName(), new BigDecimal("1080.0"), CostIngredientEnum.BANANA.getUnit(), CostIngredientEnum.BANANA.getCostPerUnit()));
        this.stock.put(IngredientEnum.MANGO.getName(), new Ingredient(IngredientEnum.MANGO.getName(), new BigDecimal("1050.0"), CostIngredientEnum.MANGO.getUnit(), CostIngredientEnum.MANGO.getCostPerUnit()));
        this.stock.put(IngredientEnum.FRUIT.getName(),new Ingredient(IngredientEnum.FRUIT.getName(), new BigDecimal("60000.0"), CostIngredientEnum.FRUIT.getUnit(),CostIngredientEnum.FRUIT.getCostPerUnit()));
        return stock;
    }


    //2.   Provide a function to list the vendor’s current inventory of ingredients
    public void listInventory() {
        System.out.println("\n--- Current Inventory ---");
        stock.values().forEach(System.out::println);
        checkLowStock();

    }
    //5. Provide a warning when any ingredient gets below the level required to make 4 more drinks
    private void checkLowStock() {
        System.out.println("\nWarnings:");
        boolean warnings = false;
        for (Ingredient ing : stock.values()) {
             BigDecimal quantityWarning = getWarningQuantity(ing.getName());
            if (ing.getQuantity().compareTo(quantityWarning)<0) {
                System.out.printf("!!! LOW STOCK: %s (Below %.2f %s)\n", ing.getName(), quantityWarning, ing.getUnit());
                warnings = true;
            }
        }
        if (!warnings) System.out.println("All stock levels healthy.");
    }

    private BigDecimal getWarningQuantity(String name) {
        BigDecimal quantityPerMl = JuiceSizeEnum.MEDIUM.getQuantity().multiply(new BigDecimal("4.00"));
        BigDecimal quantityBlender = quantityPerMl.multiply(QuantityIngredientEnum.FRUIT.getQuantityPerMl());//blender necessary
        return switch (name) {
            case "ICE" -> QuantityIngredientEnum.ICE.getQuantityPerMl().multiply(quantityPerMl);
            case "MILK" -> QuantityIngredientEnum.MILK.getQuantityPerMl().multiply(quantityPerMl);
            case "SUGAR" -> QuantityIngredientEnum.SUGAR.getQuantityPerMl().multiply(quantityPerMl);
            case "STRAWBERRY" -> QuantityFruitEnum.STRAWBERRY.getQuantity().multiply(quantityBlender);
            case "BANANA" -> QuantityFruitEnum.BANANA.getQuantity().multiply(quantityBlender);
            case "MANGO" -> QuantityFruitEnum.MANGO.getQuantity().multiply(quantityBlender);
            case "FRUIT" -> quantityBlender;
            default -> BigDecimal.ZERO;
        };
    }

    public boolean canFulfill(Map<String, BigDecimal> requirements) {
        for (var entry : requirements.entrySet()) {
            if (!stock.get(entry.getKey()).hasEnough(entry.getValue())) return false;
        }
        return true;
    }

    public void deduct(Map<String, BigDecimal> requirements) {
        requirements.forEach((name, amount) -> stock.get(name).reduceQuantity(amount));
    }

    public BigDecimal calculateCost(Map<String, BigDecimal> requirements) {
        return requirements.entrySet().stream()
                .map(e -> stock.get(e.getKey()).getCostPerUnit().multiply(e.getValue()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, Ingredient> getStock() {
        return stock;
    }


}
