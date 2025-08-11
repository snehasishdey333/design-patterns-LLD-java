package behavioural.observer;

public class NewsPaperSubscribe implements Subscriber {
    private String address;

    public NewsPaperSubscribe(String address) {
        this.address = address;
    }

    @Override
    public void update(String news) {
       System.out.println("Send newspaper to " + address + ": " + news);
    }
    
}
