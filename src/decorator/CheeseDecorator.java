package decorator;

public class CheeseDecorator implements Burger{
    private Burger burger;
    CheeseDecorator(Burger b){
        this.burger = b ;
    }
    @Override
    public String name() {
        return this.burger.name()+",Cheese";
    }

    @Override
    public Double cost() {
        return this.burger.cost()+10.00;
    }
}
