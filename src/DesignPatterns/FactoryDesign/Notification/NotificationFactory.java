package DesignPatterns.FactoryDesign.Notification;

public class NotificationFactory {

    public static Notification  getNotification(String type){
        if(type.equals("Email")){
            return new EmailNotification();
        }
        else if(type.equals("SMS")){
            return new SMSNotification();
        }
        else {
            throw new IllegalArgumentException("Invalid notification type: " + type);
        }
    }
}
