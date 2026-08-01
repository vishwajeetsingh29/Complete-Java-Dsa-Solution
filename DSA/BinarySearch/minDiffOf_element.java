package DSA.BinarySearch;
import java.util.*;
public class minDiffOf_element {
    public static int mindifference(int []arr,int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return arr[mid];
            }else if(arr[mid]<target){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        //target is smaller then first element
        if(end<0){
            return arr[start];
        }
        //target is greater then last element 
        if(start>=arr.length){
            return arr[end];
        }
        //campare nearest element
        if(target -arr[end]<=arr[start]-target){
            return arr[end];
        }
        else{
            return arr[start];
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int [n];
        int target=sc.nextInt();

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(mindifference(arr, target));
    }
}
