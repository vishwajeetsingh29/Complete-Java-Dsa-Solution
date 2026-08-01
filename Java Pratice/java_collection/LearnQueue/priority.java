package java_collection.LearnQueue;
import java.util.Comparator;
import java.util.PriorityQueue;
public class priority {
    public static void main(String[] args) {
        
        PriorityQueue<Integer>pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.offer(40 );
        pq.offer(31);
        pq.offer(35);
        pq.offer(36);
        System.out.println(pq);
        pq.poll();
        System.out.println(pq);

        System.out.println(pq.peek());
    }
}
