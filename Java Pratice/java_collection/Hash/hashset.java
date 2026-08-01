package java_collection.Hash;
import java.util.HashSet;
import java.util.Set;
public class hashset {
    public static void main(String[] args) {
        Set<Integer> set=new HashSet<>();
        set.add(10);
        set.add(2);
        set.add(14);
        set.add(23);
        set.add(90);
        System.out.println(set);
        set.remove(14);
        System.out.println(set);
        System.out.println(set.contains(2));
        System.out.println(set.isEmpty());
    }
}
