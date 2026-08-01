package Questions;
 import java.util.*;
public class sumofnum {
    public static void main(String[] args) {
//        n(n+1)/2
System.out.println("Enter first NUmber:");
System.out.println("Enter Second NUmber:");
System.out.println("Enter Third NUmber:");

Scanner input=new Scanner(System.in);
  int n=input.nextInt();
  int b;
  b= n*(n+1)/2;
  System.out.println(b);
  input.close();
        
    }
    
}
