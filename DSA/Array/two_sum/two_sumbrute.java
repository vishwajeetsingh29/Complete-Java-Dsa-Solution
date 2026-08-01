package DSA.Array.two_sum;
import java.util.*;
public class two_sumbrute {
    public static int[] two_sum(int arr[], int target){
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                 
                if(arr[i]+arr[j]==target){
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1 , -1};
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int target=input.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        int[] result=two_sum(arr, target);
        System.out.println("Indices: "+result[0]+", "+result[1]);

    }
}
