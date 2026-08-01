package java_collection.LearnQueue;
import java.util.ArrayDeque;
public class dequeue {
    public static void main(String[] args) {
        ArrayDeque<Integer> adq = new ArrayDeque<>();
        adq.offer(23);
        adq.offer(73);
        adq.offer(67);

        //offerFirst add element in first and offerLast add element in last
        adq.offerFirst(9);
        adq.offerLast(99);
        System.out.println(adq);

        //deleting method we have poll and remove but poll is best to use
        //in poll also we have to things pollfirst and polllast
        System.out.println("pollfirst:"+adq.pollFirst());
        System.out.println("polllast:"+adq.pollLast());


    }
}
