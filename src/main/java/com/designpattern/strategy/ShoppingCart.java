package com.designpattern.strategy;

public interface PaymentStrategy {
    void pay(double amount);
    String getPaymentMethod();
}

class CreditCardStrategy implements PaymentStrategy {
    private String cardNumber;
    private String cardHolder;

    public CreditCardStrategy(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[CreditCard] Thanh toán $" + amount);
        System.out.println("[CreditCard] Chủ thẻ: " + cardHolder);
        System.out.println("[CreditCard] Số thẻ: " + maskCardNumber(cardNumber));
        System.out.println("[CreditCard] ✓ Thanh toán thành công");
    }

    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }

    private String maskCardNumber(String cardNumber) {
        return cardNumber.replaceAll("\\d(?=\\d{4})", "*");
    }
}

class PayPalStrategy implements PaymentStrategy {
    private String email;

    public PayPalStrategy(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[PayPal] Thanh toán $" + amount);
        System.out.println("[PayPal] Email: " + email);
        System.out.println("[PayPal] ✓ Thanh toán thành công");
    }

    @Override
    public String getPaymentMethod() {
        return "PayPal";
    }
}

class CryptoCurrencyStrategy implements PaymentStrategy {
    private String walletAddress;

    public CryptoCurrencyStrategy(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[Crypto] Thanh toán " + amount + " USD (tương đương Bitcoin)");
        System.out.println("[Crypto] Ví: " + walletAddress.substring(0, 10) + "...");
        System.out.println("[Crypto] ✓ Giao dịch blockchain xác nhận");
    }

    @Override
    public String getPaymentMethod() {
        return "Cryptocurrency";
    }
}

public class ShoppingCart {
    private double totalAmount;
    private PaymentStrategy paymentStrategy;

    public ShoppingCart() {
        this.totalAmount = 0;
    }

    public void addItem(double price) {
        this.totalAmount += price;
        System.out.println("[Cart] Thêm item: $" + price + " (Tổng: $" + totalAmount + ")");
    }

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
        System.out.println("[Cart] Phương thức thanh toán: " + strategy.getPaymentMethod());
    }

    public void checkout() {
        if (paymentStrategy == null) {
            System.out.println("[Cart] Lỗi: Chưa chọn phương thức thanh toán!");
            return;
        }
        System.out.println("[Cart] Thanh toán tổng cộng: $" + totalAmount);
        paymentStrategy.pay(totalAmount);
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
