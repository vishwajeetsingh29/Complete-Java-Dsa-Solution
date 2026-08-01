package Arrays.delete;
import java.util.*;
public class remove {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        int pos=-1;
        int target=input.nextInt();
        for(int i=0;i<n;i++){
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
        if(pos==-1){
            System.out.println("Element not found!"+ pos);
        }
        else{
            System.out.println("ELement Found" + pos);
        }
        System.out.println("Elements after deleting");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
