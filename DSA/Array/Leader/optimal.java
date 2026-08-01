package DSA.Array.Leader;
import java.util.*;
public class optimal {
public static List<Integer> leaders(int []nums){
    int n=nums.length;
    List<Integer> result=new ArrayList<>();
    int max=nums[n-1];
    result.add(max);
    for(int i=n-2;i>=0;i--){
        if(nums[i]>max){
            result.add(nums[i]);
            max=nums[i];
        }
    }
    Collections.reverse(result);
    return result;
}    

public static void main(String[] args) {
    Scanner input =new Scanner(System.in);
    int n=input.nextInt();
    int nums[]=new int[n];

    for(int i=0;i<n;i++){
        nums[i]=input.nextInt();
    }
    List<Integer>result=leaders(nums);
    System.out.println(result);
}
}
