package factory;

import product.Drink;

public interface AbstractDrinkFactory {
    Drink createFirstOption();
    Drink createSecondOption();
}
