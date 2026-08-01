package DSA.Array.findno_apears_once;

import java.util.HashSet;
import java.util.Scanner;

public class hashset {
    public static int findno_apears(int nums[]){
        
        HashSet<Integer>set=new HashSet<>();
        for(int num:nums){    
        if(set.contains(num)){
            set.remove(num);
        }
        else{
            set.add(num);
        }
    }
    for(int num:set){
        return num;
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
        int res= findno_apears(nums);
        System.out.println(res);
    }
}
