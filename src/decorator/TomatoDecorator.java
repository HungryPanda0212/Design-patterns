package decorator;

public class TomatoDecorator implements Burger{
    private Burger burger;

    public TomatoDecorator(Burger burger) {
        this.burger = burger;
    }

    @Override
    public String name() {
        return this.burger.name()+",Tomato";
    }

    @Override
    public Double cost() {
        return this.burger.cost()+5.00;
    }
}
