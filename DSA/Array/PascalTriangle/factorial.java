package DSA.Array.PascalTriangle;

import java.util.*;
public class factorial {
    public static long factorial(int n){
        long fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        return fact;
    }
    public static long nCr(int n, int r){
        return factorial(n) / (factorial(r) * factorial(n - r));
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);

System.out.print("Enter size: ");
int n=sc.nextInt();

int[] arr=new int[n];

for(int i=0;i<n;i++){
    arr[i]=sc.nextInt();
}

for(int i=0;i<n;i++){
    System.out.print(arr[i] + " ");
}

sc.close();
    }
    
}

