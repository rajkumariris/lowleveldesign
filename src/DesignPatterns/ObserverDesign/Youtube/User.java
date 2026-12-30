package DesignPatterns.ObserverDesign.Youtube;

public class User implements  Observer{
    private String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(String videoTitle) {
        System.out.println("Notification to " + name + ": New video uploaded - " + videoTitle);
    }
}
