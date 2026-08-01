package Patterns;
import java.util.*;


public class singlelinestar {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter the Number to print the star:");
int n=input.nextInt();
    for( int i=1; i<n; i++){
        System.out.print("*");
    }
    input.close();
    }

}
