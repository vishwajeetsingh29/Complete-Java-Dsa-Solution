package Arrays.Questions;
import java.util.*;
public class minmax {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int minimun=input.nextInt();
        System.out.println("enter the array:");
        int arr[]=new int[minimun];
        int min, max;

        for(int i=0;i<minimun;i++){
            arr[i]=input.nextInt();
        }
        min= Integer.MAX_VALUE;
        max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
            if(arr[i]>max){
                max=arr[i];
            }
            input.close();
        }
        System.out.println(min );
        System.out.println(max);
     

    }
}
