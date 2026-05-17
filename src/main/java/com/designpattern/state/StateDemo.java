package com.designpattern.state;

public class StateDemo {
    public static void main(String[] args) {
        System.out.println("=== STATE PATTERN DEMO ===\n");

        Order order = new Order("ORD-001");
        System.out.println("Trạng thái: " + order.getStatus());

        System.out.println("\n--- Xử lý đơn hàng ---");
        order.process();

        System.out.println("\n--- Tiếp tục xử lý ---");
        order.process();

        System.out.println("\nTrạng thái hiện tại: " + order.getStatus());

        System.out.println("\n--- Giao hàng ---");
        order.process();

        System.out.println("\n--- Cố gắng hủy đơn ---");
        order.cancel();

        System.out.println("\nTrạng thái cuối cùng: " + order.getStatus());

        System.out.println("\n--- Đơn hàng mới ---");
        Order order2 = new Order("ORD-002");
        System.out.println("Hủy đơn hàng này ngay:");
        order2.cancel();
        System.out.println("Trạng thái: " + order2.getStatus());
    }
}
