package Level.loops.Do_While;
import java.util.*;
public class sumofdigit {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int sum=0;
        do{
            int digit=n%10;
            
            sum=sum+digit;
            n=n/10;
            
        }
        while(n!=0);
        System.out.println(sum);
    }
    
}
