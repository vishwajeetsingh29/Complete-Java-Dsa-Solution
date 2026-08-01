package Level.loops.Do_While;
import java.util.*;
public class reverse_number {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int reverse=0;
        do{ 
            int digit=n%10;
            reverse=reverse*10+digit;
            n=n/10;
        }
        while(n!=0);
        System.out.println("Reversed Number="+reverse);
    }
    
}
