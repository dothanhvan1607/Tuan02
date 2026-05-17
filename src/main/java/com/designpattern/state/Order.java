package com.designpattern.state;

public interface OrderState {
    void process(Order order);
    void cancel(Order order);
    String getStatus();
}

class PendingState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println("[OrderState] Đang xử lý đơn hàng...");
        order.setState(new ProcessingState());
        System.out.println("[OrderState] Trạng thái: Đang xử lý");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[OrderState] Hủy đơn hàng thành công!");
        order.setState(new CancelledState());
    }

    @Override
    public String getStatus() {
        return "PENDING";
    }
}

class ProcessingState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println("[OrderState] Đơn hàng đang được xử lý, chuyển sang giao hàng...");
        order.setState(new ShippedState());
        System.out.println("[OrderState] Trạng thái: Đã giao hàng");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[OrderState] Không thể hủy khi đang xử lý!");
    }

    @Override
    public String getStatus() {
        return "PROCESSING";
    }
}

class ShippedState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println("[OrderState] Giao hàng thành công!");
        order.setState(new DeliveredState());
        System.out.println("[OrderState] Trạng thái: Đã giao hàng");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[OrderState] Không thể hủy khi đã giao hàng!");
    }

    @Override
    public String getStatus() {
        return "SHIPPED";
    }
}

class DeliveredState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println("[OrderState] Đơn hàng đã hoàn thành!");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[OrderState] Không thể hủy sau khi giao hàng!");
    }

    @Override
    public String getStatus() {
        return "DELIVERED";
    }
}

class CancelledState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println("[OrderState] Đơn hàng đã bị hủy, không thể xử lý!");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[OrderState] Đơn hàng đã bị hủy rồi!");
    }

    @Override
    public String getStatus() {
        return "CANCELLED";
    }
}

public class Order {
    private String orderId;
    private OrderState currentState;

    public Order(String orderId) {
        this.orderId = orderId;
        this.currentState = new PendingState();
        System.out.println("[Order] Tạo đơn hàng: " + orderId + " - Trạng thái: " + currentState.getStatus());
    }

    public void process() {
        currentState.process(this);
    }

    public void cancel() {
        currentState.cancel(this);
    }

    public String getStatus() {
        return currentState.getStatus();
    }

    public void setState(OrderState newState) {
        this.currentState = newState;
    }

    public String getOrderId() {
        return orderId;
    }
}
