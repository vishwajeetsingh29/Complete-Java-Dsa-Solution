package Level.Mathematical_series;
import java.util.*;
public class strongNumber {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     int n=sc.nextInt();
     int org=n;
     int sum=0;
     while(n>0){
        int digit=n%10;
        int fact=1;
        for(int i=1;i<=digit;i++){
            fact*=i;
        }
        sum+=fact;
        n=n/10;
     }
     if(sum==org){
        System.out.println("Strong Number");

     }else{
        System.out.println("Not a Strong Number");
     }
    }
    
}
