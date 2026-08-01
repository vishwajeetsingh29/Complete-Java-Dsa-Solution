package DSA.BinarySearch.smallest_Divisor;
import java.util.*;
public class optimal {
    public static int smallestDiv(int[]arr,int k){
        int low =1;
        int high=0;
        for(int num:arr){
            high=Math.max(high,num);
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            int sum=0;
            for(int num:arr){
                sum+=(num+mid-1)/mid;
            }
            if(sum<=k){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int threshold=sc.nextInt();
        System.out.println(smallestDiv(arr, threshold));

    }
}
