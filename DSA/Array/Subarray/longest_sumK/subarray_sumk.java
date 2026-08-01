package DSA.Array.Subarray.longest_sumK;

import java.util.Scanner;

public class subarray_sumk {
public static int longest_sumK(int []arr,int k){
    int n=arr.length;
    int maxlen=0;
    for(int i=0;i<n;i++){
        int sum=0;
        for(int j=i;j<n;j++){
            sum+=arr[j];
        
        if(sum==k){
            maxlen=Math.max(maxlen , j-i+1);
        }
    }
}
return maxlen;   
} 

public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    int n=input.nextInt();
    int k=input.nextInt();
    int arr[]=new int [n];
    for(int i=0;i<arr.length;i++){
        arr[i]=input.nextInt();
    }
    int result=longest_sumK(arr,k);
    System.out.println(result);

}
}
