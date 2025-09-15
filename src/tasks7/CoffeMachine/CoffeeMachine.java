package tasks7.CoffeMachine;

public class CoffeeMachine implements IToBeAdded {
    protected CoffeeTypes coffeeTypes;
    protected Size size;
    protected boolean milk;
    protected int amountOfSugar;

    public CoffeeMachine(CoffeeTypes coffeeTypes, Size size) {
        this.coffeeTypes = coffeeTypes;
        this.size = size;
    }

    public CoffeeTypes getCoffeeTypes() {
        return coffeeTypes;
    }

    public Size getSize() {
        return size;
    }
}

