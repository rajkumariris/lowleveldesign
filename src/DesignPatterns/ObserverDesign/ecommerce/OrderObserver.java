package DesignPatterns.ObserverDesign.ecommerce;

public interface OrderObserver {


    public void update(int orderId, OrderStatus orderStatus);
}
