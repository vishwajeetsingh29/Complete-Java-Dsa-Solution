package DSA.Array.basic;
import java.util.*;
public class ascending_descending {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean isAscending=arr[0]<arr[arr.length-1];
        if(isAscending){
            System.out.println("Ascending");
        }
        else{
            System.out.println("Descending");
        }
    }
    
}
