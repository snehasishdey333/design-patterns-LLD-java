package behavioural.observer;
// Observer Pattern Explained
// Subject: Maintains a list of observers and notifies them of changes.

// Observers: Implement an interface to get updates from the subject.
public class Main {
    public static void main(String[] args) {
        NewsPublisher publisher = new NewsPublisher();

        Subscriber emailSubscriber = new EmailSubscriber("user@example.com");
        Subscriber mobileSubscriber = new MobileSubscriber("123-456-7890");
        Subscriber newsSubscriber=new NewsPaperSubscribe("javapur, kolkata,700032");

        publisher.subscribe(emailSubscriber);
        publisher.subscribe(mobileSubscriber);
        publisher.subscribe(newsSubscriber);

        publisher.publishNews("New Java version released!");
        publisher.publishNews("Observer pattern explained.");
    }
}
