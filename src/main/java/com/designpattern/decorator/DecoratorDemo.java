package com.designpattern.decorator;

public class DecoratorDemo {
    public static void main(String[] args) {
        System.out.println("=== DECORATOR PATTERN DEMO ===\n");

        CoffeeComponent coffee = new BasicCoffee();
        System.out.println("1. Cà phê: " + coffee.getDescription());
        System.out.println("   Giá: $" + coffee.getCost());

        coffee = new MilkDecorator(coffee);
        System.out.println("\n2. Thêm sữa: " + coffee.getDescription());
        System.out.println("   Giá: $" + coffee.getCost());

        coffee = new SugarDecorator(coffee);
        System.out.println("\n3. Thêm đường: " + coffee.getDescription());
        System.out.println("   Giá: $" + coffee.getCost());

        coffee = new WhippedCreamDecorator(coffee);
        System.out.println("\n4. Thêm kem sủi bọt: " + coffee.getDescription());
        System.out.println("   Giá: $" + coffee.getCost());

        System.out.println("\n--- Cà phê hoàn chỉnh ---");
        System.out.println("Mô tả: " + coffee.getDescription());
        System.out.println("Tổng giá: $" + coffee.getCost());
    }
}
