package DesignPatterns.FactoryDesign.Notification;

public class SMSNotification implements Notification {
    @Override
    public String sendMessage(String message) {
        return "SMS notification sent: " + message;
    }
}
