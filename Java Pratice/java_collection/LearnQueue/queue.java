package java_collection.LearnQueue;
import java.util.*;
public class queue {

    //queue is implemented using arraylist and linkedlist

    public static void main(String[] args) {
        Queue<Integer>queue =new LinkedList<>();
       queue.offer(20);
       queue.offer(78);
       queue.offer(28);
       queue.offer(23);
       queue.offer(34);
       queue.offer(56);
       System.out.println(queue);
       System.out.println(queue.poll());
    }
}
