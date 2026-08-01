package DSA.Array.majority_element;
import java.util.*;
public class brute {
    public static int majority_elementbrute(int nums[]){
        int n=nums.length;
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count>n/2){
                return nums[i];
            }
        }
        return -1;
    } 
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        System.out.print("Enter the size of element:");
        int n=input.nextInt();
        System.out.print("Enter the element's:");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
        arr[i]=input.nextInt();
    }
   int result=  majority_elementbrute(arr);
   System.out.println("mjority of Element is:"+result);
}
}
