package Search.binary_search;
import java.util.*;
public class userinput {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter Element of array:");
        int n=input.nextInt();
        int arr[]=new int[n];
        //loop to enter the array or traverse
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }

        int left, right,mid;
        left=0;
        right=n-1;
        System.out.println("Enter the target:");
         int target= input.nextInt();
         boolean found=false;

         //Binary Search starts here
         for(int i=0;i<n;i++){
            if(left>right){
                break;
            }
       mid=(left+right)/2;
       if(arr[mid]==target){
            System.out.println("Found at index" +mid);
            found = true;
            break;
     } 
    else if(arr[mid]<target){
         left=mid+1;
 }
      else{
           right =mid-1;
 }
 input.close();
}
if(!found){
System.out.println("element not Found:");
}
    }
}
