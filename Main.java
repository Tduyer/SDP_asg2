import factory.*;
import product.Drink;

public class Main {
    public static void main(String[] args) {
        System.out.println("Factory Pattern:");
        Drink coffee = DrinkFactory.createDrink("coffee");
        coffee.serve();

        Drink juice = DrinkFactory.createDrink("juice");
        juice.serve();

        System.out.println("\nAbstract Factory Pattern:");
        AbstractDrinkFactory hotFactory = new HotDrinkFactory();
        AbstractDrinkFactory coldFactory = new ColdDrinkFactory();

        Drink hot1 = hotFactory.createFirstOption();
        hot1.serve();

        Drink cold1 = coldFactory.createFirstOption();
        cold1.serve();
    }
}
