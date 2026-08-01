package DSA.BinarySearch.bitonic_Array;
import java.util.*;
public class search_element {
    public static int findpeak (int arr[]){
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]<arr[mid+1]){
                start=mid+1;
            }else{
                end=mid;
            }
          
        }
          return start;
    }
    public static int binarysearch(int arr[],int start,int end,int target,boolean isAscending){
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(isAscending){
                if(target<arr[mid]){
                    end=mid-1;
                }else{
                    start=mid+1;
                }
            }else{
                if(target<arr[mid]){
                    start=mid+1;
                }else{
                    end=mid-1;
                }
            }

            }
            return -1;
        }
    
    //main function
    public static int search(int[]arr,int target){
        int peak=findpeak(arr);
        //search in left (ascending)
        int firstTry =binarysearch(arr,0,peak,target,true);
        if(firstTry !=-1){
            return firstTry;
        }
        //search in right(descending)
        return binarysearch(arr, peak+1, arr.length-1, target, false);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int target=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(search(arr, target));
        
    }
}

