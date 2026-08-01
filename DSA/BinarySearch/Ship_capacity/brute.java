package DSA.BinarySearch.Ship_capacity;
import java.util.*;
public class brute {
        // Function to check how many days needed for given capacity
    public static int daysneeded(int[] weights,int capacity){
        int days=1;
        int load=0;
        for(int weight : weights){
            if(load + weight > capacity){
                days++;
                load=weight;
            }else{
                load +=weight;
            }
        }
        return days;
    }
        // Function to find minimum ship capacity to ship in d days
       public static int shipWithinDays(int []weights,int days){
             
        int left = Arrays.stream(weights).max().getAsInt();
      int right = Arrays.stream(weights).sum();

      for (int capacity = left; capacity <= right; capacity++) {
        int needed=daysneeded(weights, capacity);


           if(needed<=days){
            return capacity;
           }
        }
        return right;

    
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
