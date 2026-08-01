package DSA.Array.findno_apears_once;

import java.util.Scanner;

public class brute {
    public static int findno_apears_once(int nums[]){
        int n=nums.length;
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count==1){
                return nums[i];
            }

        }
        return -1;

    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=input.nextInt();
        }
        int result=findno_apears_once(nums);
        System.out.println("Number is :"+result);
            input.close();

    }
    
}
