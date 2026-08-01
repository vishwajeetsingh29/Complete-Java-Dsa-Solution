package DSA.BinarySearch.bitonic_Array;
import java.util.*;
public class bitonic {
    public static int peak_element(int arr[]){
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]<arr[mid+1]){
                start=mid+1;
            }
        else{
            end=mid-1;
        }

        }
        return arr[start];
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(peak_element(arr));
        


        
    }
    
}
