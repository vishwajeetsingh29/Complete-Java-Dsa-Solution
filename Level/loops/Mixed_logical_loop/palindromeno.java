package Level.loops.Mixed_logical_loop;
import java.util.*;
public class palindromeno {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int org=n;
        int rev=0;
        while(n>0){
            int digit=n%10;
            rev=rev*10+digit;
            n=n/10;
        }
        if(org==rev){
            System.out.println("Palidrome no.");
        }else{
            System.out.println("not palidrome number");
        }

    }
    
}
