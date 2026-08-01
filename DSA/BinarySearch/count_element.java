package DSA.BinarySearch;
import java.util.*;
public class count_element {
    public static int search(int []arr,int x, boolean findfirst){
        int start=0;
        int end=arr.length-1;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==x){
                ans=mid;
                if(findfirst){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
            else if(arr[mid]<x){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return ans;

    }
     static int searchRange(int [] arr,int x){
        int first=search(arr, x, true);
        if(first==-1){
            return 0;
        }
        int last=search(arr, x,false);
        return last-first+1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int res=searchRange(arr, x);
        System.out.println(res);
    }
}
