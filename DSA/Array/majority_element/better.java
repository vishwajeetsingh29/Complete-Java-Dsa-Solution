package DSA.Array.majority_element;
import java.util.*;
public class better {
    public static int majority_elementbetter(int nums[]){
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=nums.length;
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
            if(map.get(num)>n/2){
                return num;

            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=input.nextInt();
        }
        int result =majority_elementbetter(nums);
        System.out.println(result);

    }
    
}
