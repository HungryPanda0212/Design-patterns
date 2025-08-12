package decorator;

public class PlainBurger implements Burger{
    @Override
    public String name() {
        return "Burger --> ";
    }

    @Override
    public Double cost() {
        return 50.00;
    }
}
