package DesignPatterns.ObserverDesign.ecommerce;

public class DeliveryService implements OrderObserver {

    @Override
    public void update(int orderId, OrderStatus orderStatus) {
        System.out.println("DeliveryService: Order " + orderId + " is now " + orderStatus);
    }
}
