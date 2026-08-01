package Level.loops.Do_While;
import java.util.*;
public class fibonacciseries {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter numbers of terms: ");
        int n=input.nextInt();
        int a=0, b=1;
        int count=1;
        do{
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
            count++;
        }
        while(count<=n);
    }
    
}
