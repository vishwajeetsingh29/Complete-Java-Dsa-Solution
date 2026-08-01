package Level.questions;
import java.util.*;
public class armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int org=n;
        int count=0;
        int sum=0;
      while(n>0){ 
            int digit=n%10;
           sum =sum+(digit*digit);
            n=n/10;
        }
        if(sum==org){
            System.out.println("armstrong Number");
        }
        else{
            System.out.println("Not armstrong NUmber");
        }
    }
}
