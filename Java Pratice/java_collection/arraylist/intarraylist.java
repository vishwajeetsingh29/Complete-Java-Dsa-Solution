package java_collection.arraylist;
import java.util.*;
public class intarraylist {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(10);
        list.add(23);
        list.add(34);
        list.add(67);
        list.add(3,30);
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }
        for (Integer integer : list) {
            System.out.println("foreach element is"+ integer);
            
        }
        Iterator<Integer>it=list.iterator();
        while (it.hasNext()) {
            System.out.println("iterators"+it.next());
            
        }
    }
}
