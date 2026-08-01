package Arrays.insertion;
import java.util.*;
public class atposition {
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    //creation of array
    int n=input.nextInt();
    int arr[]=new int[n+1];
    for(int i=0; i<n;i++){
        arr[i]=input.nextInt();
    }

    int pos=input.nextInt();
    int element=input.nextInt();
    for(int j=n;j>=pos;j--){
        arr[j]=arr[j-1];
    }
    //tell which arr should not be zero
    arr[pos-1]=element;
    n++;
    //loop to print
    for(int i=0;i<n;i++){
        System.out.print(arr[i] + " ");
    }





}


    
}
