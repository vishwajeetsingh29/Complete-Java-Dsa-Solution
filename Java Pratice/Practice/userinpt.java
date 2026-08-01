package Practice;

import java.util.Scanner;
public class userinpt{
 public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    System.out.println("Enter a number:");
 int a =sc.nextInt();
 System.out.println("Enter b number:");
  int b=sc.nextInt();
  int sum=a+b;
  System.out.println(sum);
  sc.close();
    
 }
}