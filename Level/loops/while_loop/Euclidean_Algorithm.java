package Level.loops.while_loop;
import java.util.*;
public class Euclidean_Algorithm {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num1=input.nextInt();
        int num2=input.nextInt();
        int org=num1;
        int org1=num2;

        while(num2 !=0){
            int rem=num1%num2;
            num1=num2;
            num2=rem;
        }
        int gcd=num1;
        int lcm=(org*org1)/gcd;
        System.out.println("GCD"+gcd);
        System.out.println("LCM"+lcm);
    }
}
