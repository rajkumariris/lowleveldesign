package DesignPatterns.FactoryDesign.Notification;

public class Client {
    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();
        String msg = notificationService.sendNotification("SMS", "Hello, this is a test message.");
        System.out.println(msg);
    }
}
