package DesignPatterns.ObserverDesign.ecommerce;

public class EmailService implements OrderObserver {

    @Override
    public void update(int orderId, OrderStatus orderStatus) {
        System.out.println("EmailService: Order " + orderId + " is now " + orderStatus);
    }
}
