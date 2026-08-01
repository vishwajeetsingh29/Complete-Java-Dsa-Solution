package string;
import java.util.*;
public class userinput {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your First Name:");
        String name=input.next();
        System.out.println("Enter your Last Name:");
        String lastname=input.next();
        String fullname=name+" "+lastname;
        System.out.println("Name is:  "+fullname );
         input.close();
    }
   
}
