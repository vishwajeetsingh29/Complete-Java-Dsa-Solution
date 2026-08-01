package DSA.Rearrange_array_elements;
import java.util.*;
public class optimal {
    static class solution{
        public int [] Rearrange_array_elements(int [] nums){
            int n=nums.length;
            int[] solutionult=new int [n];

            int posIndex=0;
            int negIndex=1;
            for(int num:nums){
                if(num>0){
                    solutionult[posIndex]=num;
                    posIndex +=2;
                }
                else{
                    solutionult[negIndex]=num;
                    negIndex +=2;
                }
            } 
            return solutionult;
        }
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int n=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=input.nextInt();
        }
        solution obj=new solution();
        int []answer= obj.Rearrange_array_elements(nums);
System.out.println(Arrays.toString(answer));
    }
    
}
