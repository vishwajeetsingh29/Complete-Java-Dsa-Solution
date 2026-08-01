package DSA.BinarySearch.smallest_Divisor;
import java.util.*;
public class brute {
    public static int smallestDiv(int nums[],int threshold){
        int max=0;
        for(int num:nums){
            max=Math.max(max,num);
        }
        for(int divisor=1;divisor<=max;divisor++){
            int sum=0;
            for(int num:nums){
                sum+=(num+divisor-1)/divisor;
            }
            if(sum<=threshold){
                return divisor;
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
        int threshold=sc.nextInt();
        int result=smallestDiv(arr, threshold);
        System.out.println(result);
    }
    
}
