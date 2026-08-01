
package Level_one.Number;
import java.util.*;
public class swap_without_third_variable {
 public static void main(String[] args) {
       Scanner input =new Scanner(System.in);
    int a=input.nextInt();
    int b=input.nextInt();
    //swap
    a=a+b;   
    b=a-b;
    a=a-b;
     
    System.out.println("a=" +a +" \n b=" + b);
 }
 }
