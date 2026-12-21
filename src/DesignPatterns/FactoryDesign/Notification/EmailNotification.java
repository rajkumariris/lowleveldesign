package DesignPatterns.FactoryDesign.Notification;

public class EmailNotification implements Notification {
    @Override
    public String sendMessage(String message) {
        return "Email notification sent: " + message;
    }
}
