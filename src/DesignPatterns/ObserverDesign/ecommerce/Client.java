package DesignPatterns.ObserverDesign.ecommerce;

public class Client {

    public static void main(String[] args) {

        Order order = new Order(101);


        //create observers

        OrderObserver email = new EmailService();
        OrderObserver sms = new SmsService();
        OrderObserver delivery = new DeliveryService();

        // Register observers
        order.addObserver(email);
        order.addObserver(sms);
        order.addObserver(delivery);


        // Change order status
        order.updateStatus(OrderStatus.CONFIRMED);

        order.updateStatus(OrderStatus.SHIPPED);

        order.updateStatus(OrderStatus.DELIVERED);

        // Remove SMS observer
        order.removeObserver(sms);

        order.updateStatus(OrderStatus.CANCELLED);
    }
}
