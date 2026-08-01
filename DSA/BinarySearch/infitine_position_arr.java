package DSA.BinarySearch;
import java.util.*;
public class infitine_position_arr {
    public static int search(int []arr,int target){
        int start=0;
        int end=1;
        //find the range 
        while (end < arr.length && arr[end] < target) {
            int newstart=end+1;
            end=end+(end-start+1)*2;
            if(end>=arr.length){
                end=arr.length-1;
            }
            start=newstart;
        }
        //binary search
      while(start<=end){
        int mid=start+(end-start)/2;
        if(arr[mid]==target){
            return mid;
        }else if(arr[mid]<target){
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
        int target=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int result=search(arr, target);
        System.out.println(result);
    }
}
