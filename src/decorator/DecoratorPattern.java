package decorator;

public class DecoratorPattern {
    public static void main(String[] args) {
        Burger myBurger = new PlainBurger();
        myBurger = new CheeseDecorator(myBurger);
        myBurger = new LettuceDecorator(myBurger);

        System.out.println(myBurger.name());  // Plain Burger, Cheese, Lettuce
        System.out.println("Cost: $" + myBurger.cost());  // Cost: $6.5

        myBurger = new TomatoDecorator(myBurger);

        System.out.println(myBurger.name());  // Plain Burger, Cheese, Lettuce
        System.out.println("Cost: $" + myBurger.cost());  // Cost: $6.5

    }



}
