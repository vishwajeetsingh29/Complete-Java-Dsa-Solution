package DSA.Array.Subarray.longest_sumK;
import java.util.*;
public class optimal {
    public static int longest_subarray(int [] arr,int k){
        HashMap<Integer, Integer>map =new HashMap<>();
        int sum=0;
        int maxlen=0;
        for(int i=0;i<arr.length;i++){
            sum +=arr[i];
        //case 1 subarray from index 0;
        if(sum==k){
            maxlen=i+1;
        }
        //case 2 check previous prefix
        if(map.containsKey(sum-k)){
            int len=i-map.get(sum-k);
            maxlen=Math.max(maxlen,len);
        }
        //store first occurrence only
        if(!map.containsKey(sum)){
            map.put(sum,i);
        }
        }
        return maxlen; 
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int k=input.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        int result=longest_subarray(arr,k);
        System.out.println("Length of the longest subarray whose sum"+result);
    }

    
}
