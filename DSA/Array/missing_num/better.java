package DSA.Array.missing_num;
import java.util.*;
import java.util.HashSet;

public class better {
    public static int missing_num(int nums[]){
        int n=nums.length;
        HashSet<Integer> res=new HashSet<>();
        for(int num:nums){
            res.add(num);
        }
        for(int i=0;i<=n;i++){
            if(!res.contains(i)){
                return i;
            }
        }
        return -1;
        
    }
        
        public static void main(String[] args) {
            Scanner input=new Scanner(System.in);
        int a=input.nextInt();
        int nums[]=new int[a];
        for(int i=0;i<nums.length;i++){
            nums[i]=input.nextInt();
        }
        int resutl=missing_num(nums);
        System.out.println(resutl);
    }
}

