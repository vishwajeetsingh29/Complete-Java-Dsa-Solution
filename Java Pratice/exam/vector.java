package exam;
import java.util.*;
public class vector {
    public static void main(String[] args) {
        Vector<String> v =new Vector<String>();
        v.add("C++");
        v.add("Python");
        v.add("Java");
        System.out.println("Vector elements:"+v);
        Enumeration<String> e=v.elements();
        System.out.println("Using Enumeration:");
        while(e.hasMoreElements()){
            System.out.println(e.nextElement());
        }
    }
    
}
