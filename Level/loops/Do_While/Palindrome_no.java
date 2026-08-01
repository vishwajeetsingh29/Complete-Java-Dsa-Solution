package Level.loops.Do_While;
import java.util.*;
public class Palindrome_no {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int reverse=0;
        int orginal=n;
        
        do{
            int digit=n%10;
            reverse=reverse*10+digit;
            n=n/10;
        }while(n>0);

        if(orginal==reverse){
            System.out.println("Palindrome Number");
        }
        else{
            System.out.println("Not palidrome Number");
        }

        
    }
    
}
