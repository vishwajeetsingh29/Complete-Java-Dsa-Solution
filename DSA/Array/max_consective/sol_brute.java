package DSA.Array.max_consective;

import java.util.Scanner;

public class sol_brute {

    public static int maxconsecutive_ones(int nums[]){
        int max=0;
        for(int i=0;i<nums.length;i++){
            int count=0;
            for(int j=i;j<nums.length;j++){
            if(nums[j]==1){
                count++;
                max=Math.max(max, count);
            }
            else{
                break;
            }
        }
    }
    return max;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=input.nextInt();
        }
        int result=maxconsecutive_ones(nums);
        System.out.println(result);
    }


    
}
