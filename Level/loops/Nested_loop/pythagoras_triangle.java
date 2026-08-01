package Level.loops.Nested_loop;
import java.util.*;
public class pythagoras_triangle {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter base:");
        int a=sc.nextInt();
        System.out.println("enter heigth:");
        int b=sc.nextInt();

        double c=Math.sqrt(a*a+b*b);
        System.out.println("Hypotenuse="+c);

    }

    
}
