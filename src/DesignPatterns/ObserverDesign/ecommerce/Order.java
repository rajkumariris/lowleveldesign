package DesignPatterns.ObserverDesign.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderId;
    private OrderStatus orderStatus;

    public Order(int orderId) {
        this.orderId = orderId;
        this.orderStatus = OrderStatus.PLACED;
    }



    // Observer management
    private List<OrderObserver> observers = new ArrayList<>();

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(orderId, orderStatus);
        }
    }

    public void updateStatus(OrderStatus newStatus){
        this.orderStatus = newStatus;
        System.out.println(
                "\nOrder status changed to: " + newStatus
        );

        notifyObservers();
    }
}
