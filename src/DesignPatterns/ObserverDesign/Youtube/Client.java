package DesignPatterns.ObserverDesign.Youtube;

public class Client {

    public static void main(String[] args) {
        Channel channel = new Channel();

        Observer subscriber1 = new User("John");
        Observer subscriber2 = new User("Alice");
        Observer subscriber3 = new User("Bob");

        channel.subscribe(subscriber1);
        channel.subscribe(subscriber2);
        channel.subscribe(subscriber3);

        channel.uploadVideo("Design Patterns in Java");

        channel.unsubscribe(subscriber2);

        channel.uploadVideo("Observer Design Pattern");
    }
}
