package DSA.Array.missing_num.practice;
import java.util.*;
import java.util.HashSet;

public class set_practice {
    public static int missing_num(int nums[]){
        int n=nums.length;
        HashSet<Integer>result=new HashSet<>();
        for(int num:nums){
            result.add( num);
        }
        for(int i=0;i<=n;i++){
            if(!result.contains(i)){
                return i;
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
        int result=missing_num(nums);
        System.out.println(result);
    }
}
