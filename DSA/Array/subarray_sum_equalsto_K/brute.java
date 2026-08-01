package DSA.Array.subarray_sum_equalsto_K;

import java.util.Scanner;

public class brute {
    public static int subarraysum(int []nums,int k){
        int n=nums.length;
        int count=0;
        for(int start=0;start<n;start++){
            for(int end=start;end<n;end++){
                int sum=0;
                for(int i=start;i<=end;i++){
                    sum+=nums[i];
                }
                if(sum==k){
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int k=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=input.nextInt();
        }
        System.out.println(subarraysum(nums, k));
        
    }
    
}
