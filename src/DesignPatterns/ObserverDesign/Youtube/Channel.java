package DesignPatterns.ObserverDesign.Youtube;

import java.util.ArrayList;
import java.util.List;

public class Channel implements  Subject{
    private List<Observer> subscribers;
    private String latestVideo;

    public Channel() {
        subscribers = new ArrayList<>();
    }



    @Override
    public void subscribe(Observer subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Observer subscriber) {
        subscribers.remove(subscriber);
    }



    @Override
    public void notifySubscribers(String videoTitle) {
        for (Observer subscriber : subscribers) {
            subscriber.update(videoTitle);
        }
    }

    public void uploadVideo(String videoName) {

        this.latestVideo = videoName;

        System.out.println("New video uploaded: " + videoName);

        notifySubscribers(videoName);
    }
}
