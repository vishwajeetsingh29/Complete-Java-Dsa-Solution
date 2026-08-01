package DSA.BinarySearch;
import java.util.*;
public class find_element {
    public static int search (int arr[],int key){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==key){
                return mid;
            }
            if(key>arr[mid]){
                start=mid+1;
            }
            else{
               
                 end=mid-1;
            }

        }
        return -1;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int key=sc.nextInt();
        int result=search(arr, key);
        System.out.println(result);
        
    }
    
}
