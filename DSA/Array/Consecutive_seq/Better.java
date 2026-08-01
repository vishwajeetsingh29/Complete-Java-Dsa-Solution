package DSA.Array.Consecutive_seq;
import java.util.*;
public class Better{
    public int longestconsecutive(int []nums){
        if(nums.length==0){
            return 0;
        }
        Arrays.sort(nums);
        int longest=1;
        int count=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                continue;
            }
            if(nums[i]==nums[i-1]+1){
                count++;
            }
            else{
                count=1;
            }
            longest=Math.max(longest,count);
        }
        return longest;
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int n=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=input.nextInt();
        }
        Better obj = new Better();
        int result = obj.longestconsecutive(nums);
        System.out.println(result);
    }
    
}
