package Arrays.insertion;
import java.util.*;
public class insert {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n+1];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();

        }
        //for shift the array
        int pos=input.nextInt();
        int element=input.nextInt();
        //loop to reach the destination
        for(int j=n;j>=pos;j--){
            arr[j]=arr[j-1];
        }
        arr[pos-1]=element;
        n++;
        //loop to print all this things
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }




    }
    
}
