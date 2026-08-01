package DSA.Hashing;
import java.util.*;
import java.util.HashSet;
public class countingfrequency {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]= new int[n];
        for(int i =0; i< arr.length; i++){
            arr[i] = input.nextInt();
        }
        HashSet <Integer> set = new HashSet<>();
        for(int i =0;i<arr.length; i++){
            if(!set.contains(arr[i])){
                int count=0;
                for (int j=0; j<arr.length;j++){
                    if(arr[i]==arr[j]){
                        count++;
                    }
                }
                System.out.println(arr[i]+ "->"+count);
                set.add(arr[i]);
            }
        }



    }
}
