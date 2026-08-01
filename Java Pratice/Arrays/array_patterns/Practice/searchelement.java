package Arrays.array_patterns.Practice;
import java.util.*;
public class searchelement {
    public static void main(String[] args) {
        int arr[]={10,30,50,90};

      for(int i=0;i<arr.length;i++){
        System.out.print(arr[i] + " ");
      }
              System.out.println();


      int target=50;
      int pos=-1;
      for(int i=0;i<arr.length;i++){
        if(arr[i]==target){
            pos=i;
            break;
        }
      }
      if(pos==-1){
        System.out.println("Element not Found");
      }
      else{
        System.out.println("Found at postion:" + pos);
      }
    }
    
}
