package DSA.Array.Question;

import java.util.Scanner;

public class zero_at_end {
    public static void zero_at_end(int nums[]){
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                j++;
            }
        }

    }

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int n=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=input.nextInt();
        }
        zero_at_end(nums);
        for(int i=0;i<n;i++){
            System.out.print(nums[i]+" ");
        }

    }
}