import com.formos.test.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author saira
 */
public class Main {
    private final Inventory inventory = new Inventory();
    private final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Main main = new Main();
        main.menu();
    }
    public void menu() {
        System.out.println("Welcome to the Street Vendor Management System");
        while (true) {
            System.out.println("\n1. Sell Juice | 2. View Inventory | 3. Exit");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> sellJuice();
                case "2" -> inventory.listInventory();
                case "3" -> System.exit(0);
                default -> System.out.println("Invalid option.");
            }
        }
    }
    //3.   Allow the vendor to sell a drink and reduce inventory accordingly
    private void sellJuice() {
        // 7.   Allow the vendor to sell 3 sizes (small, medium, and large)
        System.out.println("Select Size: 1. Small (100 ml) | 2. Medium (300 ml) | 3. Large (500ml)");
        JuiceSizeEnum size = switch (scanner.nextLine()) {
            case "2" -> JuiceSizeEnum.MEDIUM;
            case "3" -> JuiceSizeEnum.LARGE;
            default -> JuiceSizeEnum.SMALL;
        };

        // 6.   Allow the vendor to sell a mixed fruit drink (for example, banana and strawberry) and reduce inventory accordingly
        System.out.println("Select Flavor: 1. Strawberry | 2. Banana | 3. Mango | 4. MixOne (Strawberry, Banana)| 5. MixTwo (Strawberry, Banana, Mango)");
        List<QuantityFruitEnum> selectedFruits = new ArrayList<>();
        String flavorChoice = scanner.nextLine();
        switch (flavorChoice) {
            case "1" -> selectedFruits.add(QuantityFruitEnum.STRAWBERRY);
            case "2" -> selectedFruits.add(QuantityFruitEnum.BANANA);
            case "3" -> selectedFruits.add(QuantityFruitEnum.MANGO);
            case "4" -> { selectedFruits.add(QuantityFruitEnum.STRAWBERRY); selectedFruits.add(QuantityFruitEnum.BANANA); }
            case "5" -> { selectedFruits.add(QuantityFruitEnum.STRAWBERRY); selectedFruits.add(QuantityFruitEnum.BANANA); selectedFruits.add(QuantityFruitEnum.MANGO); }
            default -> { System.out.println("Invalid flavor."); return ; }
        }
        Map<String, Ingredient> ingredients = inventory.getStock();
        Map<String, BigDecimal> requirements = calculateRequirements(size, selectedFruits);

        Map<String, BigDecimal> quantityStock = ingredients.entrySet().stream()
                .collect(Collectors.toMap(
                        e -> e.getKey(),
                        e -> e.getValue().getQuantity()
                ));
        // 4. Deny sale if not enough ingredients
        for (var entry : requirements.entrySet()) {
            if (quantityStock.get(entry.getKey()).compareTo(entry.getValue()) < 0) {
                System.err.println("Not enough " + entry.getKey() + " in inventory "+quantityStock.get(entry.getKey())+". "+"Requerided "+entry.getValue());
                return;
            }
        }

        //8.  Provide costs for each ingredient and set prices for each drink to ensure she makes a profit
        BigDecimal cost = inventory.calculateCost(requirements);
        BigDecimal price = cost.multiply(new BigDecimal("2.0")).setScale(2, RoundingMode.HALF_UP);

        //6.   Allow the vendor to sell a mixed fruit drink (for example, banana and strawberry) and reduce inventory accordingly
        inventory.deduct(requirements);
        System.out.printf("Sale successful! Price: $%s\n", price);
    }
    private Map<String, BigDecimal> calculateRequirements(JuiceSizeEnum size, List<QuantityFruitEnum> fruits) {
        if(fruits == null || fruits.isEmpty()) System.out.printf("There must be a flavor");
        if(size == null ) System.out.printf("There must be a size");
        Map<String, BigDecimal> required = new HashMap<>();
        BigDecimal quantityBlender = QuantityIngredientEnum.FRUIT.getQuantityPerMl().multiply(size.getQuantity());//blender necessary in ml
        BigDecimal quantityBlenderFruit = quantityBlender.divide(BigDecimal.valueOf(fruits.size())) ;
        BigDecimal quantity = fruits.stream().map(QuantityFruitEnum::getQuantity).reduce(BigDecimal.ZERO,BigDecimal::add).setScale(2);//g/ml
        BigDecimal factor = (quantity.multiply(quantityBlender)).divide(quantity.multiply(quantityBlenderFruit));

        for(QuantityFruitEnum fruit: fruits){
            required.put(fruit.name(),factor.multiply(fruit.getQuantity()).multiply(quantityBlenderFruit));
        }

        required.put(QuantityIngredientEnum.FRUIT.name(),quantityBlender);
        required.put(QuantityIngredientEnum.ICE.name(), QuantityIngredientEnum.ICE.getQuantityPerMl().multiply(size.getQuantity()));
        required.put(QuantityIngredientEnum.MILK.name(), QuantityIngredientEnum.MILK.getQuantityPerMl().multiply(size.getQuantity()));
        required.put(QuantityIngredientEnum.SUGAR.name(), QuantityIngredientEnum.SUGAR.getQuantityPerMl().multiply(size.getQuantity()));

        return required;
    }
}