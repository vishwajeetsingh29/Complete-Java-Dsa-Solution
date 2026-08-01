package Arrays.insertion;
import java.util.*;
public class insertAtfront {
    public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    int n=input.nextInt();
    int arr[]=new int[n+1];

    for(int i=0;i<=n;i++){
        arr[i]=input.nextInt();
    }
    System.out.println("Enter the element you want to Insert:");
    int x =input.nextInt();
    int pos=input.nextInt();

    //shifting
    for(int i=n;i>=pos;i--){
        arr[i]=arr[i-1];
    }
    arr [pos-1]=x;
    System.out.println("element is inserted:");
    for(int i=0;i<=n;i++){
        System.out.print(arr[i] + " ");
    }




 }

}