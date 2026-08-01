package string;
import java.util.*;
public class concate {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the First Name:");
        String name=input.next();
        System.out.println("Enter the Last name:");
        String lastname=input.next();
        String fullname=(name.concat(lastname));
        System.out.println("Full Name is: "+ fullname);
        System.out.println("Length of String is:" + fullname.length());

        for(int i=0; i<fullname.length();i++){
            System.out.println(fullname.charAt(i));
        }
        input.close();
    }
}
