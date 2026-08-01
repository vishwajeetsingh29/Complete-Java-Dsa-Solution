package DSA.Rearrange_array_elements;
import java.util.*;
public class brute {
    public static int[] Rearrange_array_elements(int nums[]){
        int n=nums.length;
        ArrayList<Integer>pos=new ArrayList<>();
        ArrayList<Integer>neg=new ArrayList<>();

        for(int num:nums){
            if(num>0){
                pos.add(num);
            }
            else{
                neg.add(num);
            }
        }
        int [] result=new int[n];
        for(int i=0;i<n/2;i++){
            result[2*i]=pos.get(i);
            result[2*i+1]=neg.get(i);

        }
        return result;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int nums[] =new int[n];

        int[] res=Rearrange_array_elements(nums);
        System.out.println(Arrays.toString(res));
    }
}
