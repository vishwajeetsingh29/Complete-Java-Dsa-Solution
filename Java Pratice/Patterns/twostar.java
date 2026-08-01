package Patterns;
import java.util.*;
public class twostar {
 public static void main(String[] args) {
    Scanner input= new Scanner(System.in);
    System.out.println("Enter the Number:");
    int x = input.nextInt();
    System.out.println("Enter the Number:");
    int y = input.nextInt();
    for(int i=1; i<=x; i++){
        for(int j=1; j<=y;j++){
        System.out.print("*");
    }
    System.out.println();
    input.close();
 }   
}
}