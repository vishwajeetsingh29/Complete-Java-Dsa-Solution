package DSA.BinarySearch.Ship_capacity;
import java.util.*;
public class optimal {
    public static int countDays(int []weights,int capacity){
        int days=1;
        int load=0;
        for(int weight:weights){
            if(load+weight>capacity){
                days++;
                load=weight;
            }
            else{
                load+=weight;
            }
        }
        return days;
    }
    public static int shipWithinDays(int []weights,int days){
     int left=Arrays.stream(weights).max().getAsInt();
     int right=Arrays.stream(weights).sum();

     while(left<=right){
        int mid=left+(right-left)/2;
        int needed=countDays(weights,mid);
        if(needed<=days){
            right=mid-1;
        }
        else{
            left=mid+1;
        }

     }
     return left;
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int days=sc.nextInt();
        System.out.println(shipWithinDays(arr, days));
    }
}
