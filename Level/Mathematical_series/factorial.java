package Level.Mathematical_series;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int fact=1;
        int sum=0;
        for(int i=1;i<=n;i++){
            fact=fact*i;
            System.out.println(fact);
            sum=sum+fact;
        }
        System.out.println(sum);
    }
    
}
