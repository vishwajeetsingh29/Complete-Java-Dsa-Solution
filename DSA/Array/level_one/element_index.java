package DSA.Array.level_one;
import java.util.*;

public class element_index{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=input.nextInt();
           // System.out.print(arr[i]+" ");


        }

        System.out.println("Enter the element Index you want to know:");
        int element=input.nextInt();
      

        int idx=-1;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==element){
                idx=i;
                break; 
            }
        }
        System.out.println(idx);
    }
}