package Level_one.Number;
import java.util.*;
public class root {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter No : ");
        int a =input.nextInt();
        System.out.println("Enter No : ");
        int b=input.nextInt();
        double sqroot=Math.sqrt(a);
        double cbroot=Math.cbrt(b);
        System.out.println("Square Root : " +sqroot);
        System.out.println("Cube Root : " + cbroot);
    }
}
