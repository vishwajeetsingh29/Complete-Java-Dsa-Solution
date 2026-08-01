package Map;
import java.util.HashMap;
import java.util.TreeMap;
public class treemap {
    public static void main(String[] args) {
        TreeMap<String,Integer>numbers = new TreeMap<>();
        numbers.put("one", 1);
        numbers.put("Two", 2);
        numbers.put("Three", 3);
        numbers.put("Four", 4);

        System.out.println(numbers);
        numbers.remove("Two");
        System.out.println(numbers);

    }
}
