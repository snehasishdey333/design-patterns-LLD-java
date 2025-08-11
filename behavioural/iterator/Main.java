package behavioural.iterator;
// Iterator pattern is used when:

// You want to traverse a collection without exposing its internal structure.

// You provide a common interface for iteration (hasNext(), next()).
public class Main {
    public static void main(String[] args) {
        YoutubeChannelManagement carryminati=new YoutubeChannelManagement();
        carryminati.addSubscriber(new Subscriber("John","12345"));
        carryminati.addSubscriber(new Subscriber("Snehasish Dey", "687"));
        carryminati.addSubscriber(new Subscriber("Julie", "3452"));

        ChannelIterator ci=carryminati.getIterator();
        while(ci.hasNext()){
            Subscriber s=(Subscriber)ci.next();
            System.out.println(s.getName());
        }

        
    }
    
}
