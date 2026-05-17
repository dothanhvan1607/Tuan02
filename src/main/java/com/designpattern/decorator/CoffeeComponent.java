package com.designpattern.decorator;

public interface CoffeeComponent {
    double getCost();
    String getDescription();
}

class BasicCoffee implements CoffeeComponent {
    @Override
    public double getCost() {
        return 2.0;
    }

    @Override
    public String getDescription() {
        return "Cà phê đen";
    }
}

abstract class CoffeeDecorator implements CoffeeComponent {
    protected CoffeeComponent coffee;

    public CoffeeDecorator(CoffeeComponent coffee) {
        this.coffee = coffee;
    }

    @Override
    public double getCost() {
        return coffee.getCost();
    }

    @Override
    public String getDescription() {
        return coffee.getDescription();
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(CoffeeComponent coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.5;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Sữa";
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(CoffeeComponent coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.3;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Đường";
    }
}

class WhippedCreamDecorator extends CoffeeDecorator {
    public WhippedCreamDecorator(CoffeeComponent coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.7;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Kem sủi bọt";
    }
}

public class CoffeeShop {
    public static void main(String[] args) {
        CoffeeComponent coffee = new BasicCoffee();
        System.out.println("1. Cà phê: " + coffee.getDescription() + " - Giá: $" + coffee.getCost());

        coffee = new MilkDecorator(coffee);
        System.out.println("2. Cà phê: " + coffee.getDescription() + " - Giá: $" + coffee.getCost());

        coffee = new SugarDecorator(coffee);
        System.out.println("3. Cà phê: " + coffee.getDescription() + " - Giá: $" + coffee.getCost());

        coffee = new WhippedCreamDecorator(coffee);
        System.out.println("4. Cà phê: " + coffee.getDescription() + " - Giá: $" + coffee.getCost());
    }
}
