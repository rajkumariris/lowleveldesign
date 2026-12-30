package DesignPatterns.ObserverDesign.Youtube;

public interface Subject {

    void subscribe(Observer subscriber);

    void unsubscribe(Observer subscriber);

    void notifySubscribers(String videoTitle);

    public void uploadVideo(String videoName);
}
