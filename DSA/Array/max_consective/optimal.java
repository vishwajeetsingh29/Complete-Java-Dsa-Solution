package DSA.Array.max_consective;
import java.util.*;
public class optimal {
    public static int findmaxconsecutive(int nums[]){
        int count=0;
        int max=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                count++;
                if(count>max){
                    max=count;
                }
            }
            else{
                count=0;
            }
        }
        return max;

    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=input.nextInt();
        }
        int result=findmaxconsecutive(nums);
        System.out.println(result);

    }
}
