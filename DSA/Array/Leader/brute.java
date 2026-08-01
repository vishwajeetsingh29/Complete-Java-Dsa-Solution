package DSA.Array.Leader;
import java.util.*;
public class brute {
    public static List<Integer>leader(int[]arr){
        int n=arr.length;
        List<Integer>result=new ArrayList<>();
        for(int i=0;i<n;i++){
            boolean isleader=true;
            for(int j=i+1;j<n;j++){
                if(arr[j]>arr[i]){
                    isleader=false;
                    break;
                }
            }
            if(isleader){
                result.add(arr[i]);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
         List<Integer>result=leader(arr);

         
        System.out.println(result);

    }
}
