package decorator;

public class LettuceDecorator implements Burger{
    private Burger burger;
    public LettuceDecorator(Burger burger) {
        this.burger = burger;

    }

    @Override
    public String name() {
        return this.burger.name()+",Lettuce";
    }

    @Override
    public Double cost() {
        return this.burger.cost()+5.00;
    }
}
