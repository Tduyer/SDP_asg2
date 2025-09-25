package product;

public class Juice implements Drink {
    @Override
    public void serve() {
        System.out.println("Serving fresh juice");
    }
}
