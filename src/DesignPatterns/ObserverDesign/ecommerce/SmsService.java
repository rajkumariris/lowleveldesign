package DesignPatterns.ObserverDesign.ecommerce;

public class SmsService implements OrderObserver {

    @Override
    public void update(int orderId, OrderStatus orderStatus) {
        System.out.println("SmsService: Order " + orderId + " is now " + orderStatus);
    }
}
