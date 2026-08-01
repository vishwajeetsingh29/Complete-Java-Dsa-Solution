package DSA.Array.findno_apears_once;

import java.util.Scanner;

public class optimal {
    public static int singlenumber(int []nums){
        int result=0;
        for(int i=0;i<nums.length;i++){
            result=result^nums[i];
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=input.nextInt();
        }
        int result=singlenumber(nums);
        System.out.println(result);
    }
    
}
