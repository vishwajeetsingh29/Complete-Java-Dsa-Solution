package java_collection.arraylist;
import java.util.*;
public class arraylist {
    public static void main(String[] args) {
        
    
ArrayList<String> name=new ArrayList<>();
name.add("vishwajeet");
name.add("himanshu");
name.add("ravi");
name.add("Rahul");
for(int i=0;i<name.size();i++){
System.out.println(name.get(i));
}


//Searching element
boolean found=name.contains("rahul");
System.out.println(found );

//second method for searching 
int index=name.indexOf("ravi");
if(index != -1){
    System.out.println("Element Found at index:"+index);
}
else{
    System.out.println("Element not found:");
}


}
}