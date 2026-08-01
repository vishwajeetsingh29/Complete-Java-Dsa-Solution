package Level.Mathematical_series;
import java.util.*;
public class sumOf_fibonacci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=0;
        int b=1;
        int sum=0;
        for(int i=0;i<n;i++){
            System.out.print(a+" ");
            sum=sum+a;
            int next=a+b;
            a=b;
            b=next;  
        }
    }
    
}
