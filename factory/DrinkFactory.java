package factory;

import product.*;

public class DrinkFactory {
    public static Drink createDrink(String type) {
        return switch (type.toLowerCase()) {
            case "coffee" -> new Coffee();
            case "tea" -> new Tea();
            case "juice" -> new Juice();
            default -> throw new IllegalArgumentException("Unknown drink: " + type);
        };
    }
}
