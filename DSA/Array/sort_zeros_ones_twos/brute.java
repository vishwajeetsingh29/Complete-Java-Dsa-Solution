package DSA.Array.sort_zeros_ones_twos;
import java.util.*;

public class brute {
    public static void sort_zeros_ones_twos(int arr[]){
        Arrays.sort(arr);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        sort_zeros_ones_twos(arr);
        for(int i=0;i<n;i++){
        //sort_zeros_ones_twos(arr);
        System.out.println(arr[i]+" ");
    }
}
}
