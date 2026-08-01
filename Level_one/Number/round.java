package Level_one.Number;
import java.util.*;

public class round {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A:");
        int a =input.nextInt();
        System.out.println("Enter B:");
        int b =input.nextInt();
        System.out.println("Enter C:");
        int c =input.nextInt();


        double result=(a+b+c)/3.0;
        System.out.println("Average result : "+ Math.round(result));
    }
    
}
