package DSA.Array.level_one;
import java.util.*;
//you have given array and from that you have to find min and mix and difference of that element
public class span {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
         
         int n=input.nextInt();
         int arr[]=new int[n];
         for(int i=0;i<arr.length;i++){
            arr[i]=input.nextInt();

         }
         int min=arr[0];
         int max=arr[0];
         for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
           if(arr[i]<min){
               min=arr[i];
            }

         }
         int span=max-min;
         System.out.println(span);

    }
}
