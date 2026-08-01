package java_collection.Hash;
import java.util.LinkedHashSet;
import java.util.Set;
public class linkedset {
    public static void main(String[] args) {
        Set<Integer> set = new LinkedHashSet<>();
        set.add(20);
        set.add(34);
        set.add(10);
        set.add(29);
        System.out.println(set);
        set.remove(34);
        System.out.println(set);
        System.out.println(set.contains(20));
        System.out.println(set.isEmpty());
    }
}
