package DSA.BinarySearch;
import java.util.*;
public class ceil {
    public static int ceilindex(int arr[],int x){
        int start=0;
        int end=arr.length-1;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]>=x){
                ans=arr[mid];
                end=mid-1;
            }else{
                start=mid+1;
            }

        }
        return ans;

    }
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("enter the input");
      int n=sc.nextInt();
      System.out.println("enter the target ceil");
      int x=sc.nextInt();
      int arr[]=new int[n];
      for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
      }
      int res=ceilindex(arr, x);
      System.out.println(res);
        
    }
    
}
