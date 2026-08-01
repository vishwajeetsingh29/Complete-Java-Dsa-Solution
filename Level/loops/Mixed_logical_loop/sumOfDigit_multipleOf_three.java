package Level.loops.Mixed_logical_loop;
import java.util.*;
public class sumOfDigit_multipleOf_three {
public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     int n=sc.nextInt();
     int sum=0;
     while(n>0){
        int digit=n%10;
        if(digit%3==0){
            sum+=digit;
        }
        n=n/10;
     }
     System.out.println(sum);
}
       
}
