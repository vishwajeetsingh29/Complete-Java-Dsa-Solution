package DSA.Array.sort_zeros_ones_twos;
import java.util.*;
public class better {
    public static void sort_zeros_ones_twos(int arr[]){
        int count0=0;
        int count1=0;
        int count2=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0)
                count0++;
            else if(arr[i]==1)
                count1++;
            else
                count2++;
        }
        int i=0;
        while(count0>0){
            arr[i++]=0;
            count0--;
        }
        while(count1>0){
            arr[i++]=1;
            count1--;
        }
        while(count2>0){
            arr[i++]=2;
            count2--;
        }
        
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        sort_zeros_ones_twos(arr);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
         
    }
}
