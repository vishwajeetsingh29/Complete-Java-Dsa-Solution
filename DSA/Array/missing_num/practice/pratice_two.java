package DSA.Array.missing_num.practice;

import java.util.Scanner;

public class pratice_two {
    public static int missing_num(int nums[]){
        int n=nums.length;
        int totalsum=n*(n+1)/2;
        int missingno_sum=0;
        // missing sum is happening with array element
        for(int num:nums){
            missingno_sum +=num;

        }
        return totalsum-missingno_sum;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=input.nextInt();
        }
        int result=missing_num(nums);
        System.out.println("Missing Number is " +result);
        input.close();
    }

    
}
