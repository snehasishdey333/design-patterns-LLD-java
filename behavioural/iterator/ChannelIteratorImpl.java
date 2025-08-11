package behavioural.iterator;

import java.util.List;

public class ChannelIteratorImpl implements ChannelIterator {
    private List<Subscriber> list;
    private int length;
    private int position=0;
    public ChannelIteratorImpl(List<Subscriber> list){
        this.list=list;
        this.length=list.size();
    }

    @Override
    public boolean hasNext() {
        if(position>=length || list.get(position)==null){
            return false;
        }
        else{
            return true;
        }
    }

    @Override
    public Object next() {
       Subscriber s=list.get(position);
       position+=1;
       return s;
    }
}
