package DSA.Array.nextpermutation;
import java.util.*;
public class optimal {
    public static void nextpermutation(int []nums){
        int n=nums.length;
        int index=-1;

        //find breapoint
        int i=n-2;
        while(i>=0 && nums[i]>=nums[i+1]){
            i--;
        }
      
        // Step 2: Swap with next greater element

        if(i>=0){
            int j=n-1; 
            while(nums[j]<=nums[i]){
                j--;
            }
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
        }
        int start =i+1;
        int end=n-1;
        while(start<end){
            int temp =nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();

        }
        nextpermutation(nums);
        for(int num:nums){
            System.out.println(num+" ");
        }
    }
    
}
