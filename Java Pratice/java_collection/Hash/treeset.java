package java_collection.Hash;
import java.util.TreeSet;
public class treeset {
    public static void main(String[] args) {
        TreeSet<Integer> set= new TreeSet<>();
        set.add(53);
        set.add(67);
        set.add(26);
        set.add(34);
        System.out.println(set);

        set.remove(67);
        System.out.println(set);

        System.out.println(set.contains(21));
        System.out.println(set.isEmpty());
        System.out.println(set.size());

    }
    
}
