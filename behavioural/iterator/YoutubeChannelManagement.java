package behavioural.iterator;

import java.util.ArrayList;

public class YoutubeChannelManagement {
    private ArrayList<Subscriber> subscribers=new ArrayList<>();
    

    public void addSubscriber(Subscriber s){
        System.out.println(s.getName() +" Subscriber added!");
        subscribers.add(s);
    }
    public void removeSubscriber(Subscriber s){
        System.out.println(s.getName()+ " Subscriber removed!");
        subscribers.remove(s);
    }

    public ChannelIterator getIterator(){
        return new ChannelIteratorImpl(subscribers);
    }
}
