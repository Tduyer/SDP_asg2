package factory;

import product.*;

public class HotDrinkFactory implements AbstractDrinkFactory {
    @Override
    public Drink createFirstOption() {
        return new Coffee();
    }

    @Override
    public Drink createSecondOption() {
        return new Tea();
    }
}
