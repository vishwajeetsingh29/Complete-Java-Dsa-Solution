package DSA.BinarySearch.Occurance;
import java.util.*;
public class first_last {
    public static int search(int arr[],int target,boolean findfirst){
        int start=0;
        int end=arr.length-1;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                ans=mid;

                if(findfirst){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return ans;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int target=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int first=search(arr, target, true);
        int last=search(arr, target, false);
        System.out.println("First occurance:"+first);
        System.out.println("last Occurance: "+last);
        
    }
    
}
