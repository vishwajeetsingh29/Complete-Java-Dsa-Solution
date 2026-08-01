package DSA.BinarySearch.allocation;
import java.util.*;
public class allocation {
    public static int findpage(int []arr,int k ){
        int n=arr.length;
        
        if(k>n){
            return -1;
        }
        int low=arr[0];
        int high=0;
        for(int pages:arr){
            low=Math.max(low,pages);
            high+=pages;
        }
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isValid(arr,n,k,mid)){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
    static boolean isValid(int[]arr,int n,int k,int mid){
        int student=1;
        int pages=0;
        for(int i=0;i<n;i++){
            if(pages+arr[i]<=mid){
                pages+=arr[i];
            }else{
                student++;
                pages=arr[i];
                if(student>k){
                    return false;
                }
            }

        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int arr[]=new int[m];
        for(int i=0;i<m;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        int result= findpage(arr,k);
       System.out.println(result);
    }
}
