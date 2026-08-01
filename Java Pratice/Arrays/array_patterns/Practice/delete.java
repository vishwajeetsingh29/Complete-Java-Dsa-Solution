package Arrays.array_patterns.Practice;
import java.util.*;
public class delete {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }

        System.out.println("Enter the Target:");
        int target=input.nextInt();
        int pos=-1;
        for(int i=0; i<n-1;i++){
           
            if(arr[i]==target){
                pos=i;
                break;
            }
            
        }
        if(pos!=-1){
            for(int i=pos;i<n-1;i++){
                 arr[i]=arr[i+1];
            }
                n--;
                 
            }

            //output print 
            if(pos==-1){
                System.out.println("Element Not Found:"+pos);
            }
            else{
                System.out.println("Element Found at postion:" + pos);
            }
            System.out.println("Array after deletion:");
            for(int i=0;i<n;i++){
                System.out.println(arr[i] + " ");
            }
    }
}
