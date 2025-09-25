package factory;

import product.*;

public class ColdDrinkFactory implements AbstractDrinkFactory {
    @Override
    public Drink createFirstOption() {
        return new Juice();
    }

    @Override
    public Drink createSecondOption() {
        return new Tea();
    }
}
