package exam;
import java.util.*;

public class stack {
    public static void main(String[] args) {
        Stack <String> s=new Stack<String>();
        s.push("apple");
        s.push("banana");
        s.push("cherry");
        System.out.println("Stack"+s);
        System.out.println("Top element: "+s.peek());
        s.pop();
        System.out.println("after pop"+s);
    }
    
}
