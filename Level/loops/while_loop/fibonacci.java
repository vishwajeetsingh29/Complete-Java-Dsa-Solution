package Level.loops.while_loop;
import java.util.*;
public class fibonacci {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        int n=input.nextInt();
        int a=input.nextInt();
        int b=input.nextInt();
        System.out.println("Fibonacci Series:");

        for(int i=1;i<=n;i++){
            System.out.println(a+" ");
            int next=a+b;
            a=b;
            b=next;
        }
    }
    
}
