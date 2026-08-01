package DSA.Hashing;
import java.util.*;
public class hashset {
    public static void main(String[] args) {
        //Creating
        HashSet<Integer> set = new HashSet<>();
        //insert
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1); //list.add(el)

        //size of set
        System.out.println("size of set is : "+ set.size());

        // print all the element
        System.out.println(set);

        //search- contains
        if(set.contains(1)){
            System.out.println("set contains 1");
        }
        if(!set.contains(6)){
            System.out.println("does not contain");
        }
          
        //delete
        set.remove(1);
        if(!set.contains(1)){
            System.out.println("does not contain 1 - we deleted 1 ");
        }

    }
}
