package com.designpattern.strategy;

public class StrategyDemo {
    public static void main(String[] args) {
        System.out.println("=== STRATEGY PATTERN DEMO ===\n");

        ShoppingCart cart = new ShoppingCart();
        
        System.out.println("--- Thêm sản phẩm ---");
        cart.addItem(15.99);
        cart.addItem(24.50);
        cart.addItem(10.00);

        System.out.println("\n--- Thanh toán bằng Credit Card ---");
        cart.setPaymentStrategy(new CreditCardStrategy("1234-5678-9012-3456", "Nguyen Van A"));
        cart.checkout();

        System.out.println("\n--- Giỏ hàng mới ---");
        ShoppingCart cart2 = new ShoppingCart();
        cart2.addItem(50.00);
        cart2.addItem(30.00);

        System.out.println("\n--- Thanh toán bằng PayPal ---");
        cart2.setPaymentStrategy(new PayPalStrategy("user@example.com"));
        cart2.checkout();

        System.out.println("\n--- Giỏ hàng thứ ba ---");
        ShoppingCart cart3 = new ShoppingCart();
        cart3.addItem(100.00);

        System.out.println("\n--- Thanh toán bằng Cryptocurrency ---");
        cart3.setPaymentStrategy(new CryptoCurrencyStrategy("1A1z7agoat2Bt89zn1XQDb8xYpYzgyQQXe"));
        cart3.checkout();
    }
}
