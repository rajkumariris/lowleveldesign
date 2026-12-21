package DesignPatterns.FactoryDesign.Notification;

public class NotificationService {


    public String sendNotification(String type, String message)
    {
        Notification notification=  NotificationFactory.getNotification(type);
         String str = notification.sendMessage(message);
         return str;
    }
}
