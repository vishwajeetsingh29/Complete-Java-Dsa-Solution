package DSA.Hashing;
import java.util.HashSet;
import java.util.Iterator;
public class hash_iterator {
    public static void main(String[] args) {
         {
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

        //Iterator
        Iterator it=set.iterator();
        //Iterator functions :- hasNext, next

        while(it.hasNext()){
            System.out.println(it.next());
        }
          
        
    }
}

    }
    

