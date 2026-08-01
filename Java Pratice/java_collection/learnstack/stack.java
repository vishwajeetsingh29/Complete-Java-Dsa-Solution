package java_collection.learnstack;
import java.util.*;
public class stack {
    public static void main(String[] args) {
        Stack<String>animals=new Stack<>();
        animals.push("Beer");
        animals.push("Tiger");
        animals.push("Lion");
        animals.push("Elephant");
        animals.push("Horse");
        animals.push("Dog");


     for(int i=0;i<animals.size();i++){
        System.out.println(animals.get(i));
     }
     if(animals.contains("Beer")){
        System.out.println("element is in animals");
     }
     else{
        System.out.println("Element not found");
     }
     animals.peek();
     System.out.println("Element is "+ animals );

    }
}
