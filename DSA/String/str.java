package DSA.String;

import java.util.Scanner;

public class str {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
        }
        int smallest=arr[0];
        int secondsmallest=-1;

        for(int i=1;i<arr.length;i++){
            if(arr[i]<smallest){
             secondsmallest=smallest;
                smallest=arr[i];
            }else if(arr[i] >secondsmallest && arr[i]!=smallest){
             secondsmallest=arr[i];

            }
        }
    }
}
