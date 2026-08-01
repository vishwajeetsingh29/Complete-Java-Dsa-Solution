package Level.loops.Do_While;
import java.util.*;
public class Armstrong_no {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int org=n;
        
        do{
            int digit=n%10;
             sum=sum+(digit*digit*digit);
             n=n/10;
        }while(n>0);

        if(sum==org){
            System.out.println("Armstrong Number");
        }
        else{
            System.out.println("Not Armstrong Number");
        }

    }
    
}
