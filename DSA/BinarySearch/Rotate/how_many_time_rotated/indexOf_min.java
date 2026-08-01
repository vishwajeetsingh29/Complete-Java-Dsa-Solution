package DSA.BinarySearch.Rotate.how_many_time_rotated;

import java.util.Scanner;

public class indexOf_min {
    public static int search(int arr[]){
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[end]){
                start=mid+1;
            }
             else{
                end=mid;
            }
            
        }
       
        return start;
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);           System.out.println("Array size");
        int n=sc.nextInt();
        System.out.println("enter the no of element");
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
       int result=search(arr);
       System.out.println(result);

        
    }
    
}
