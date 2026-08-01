package DSA.BinarySearch;
import java.util.*;
public class descending_order {
public static int BinarySearch(int []arr, int target){
    int start=0;
    int end =arr.length-1;
    while(start<=end){
        int mid=start+(end-start)/2;
        if(arr[mid]==target){
            return mid;
        }
        else if(arr[mid]<target){
            end=mid-1;
        }
        else{
            start=mid+1;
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
    int target=sc.nextInt();
    System.out.println(BinarySearch(arr, target));


}
}
