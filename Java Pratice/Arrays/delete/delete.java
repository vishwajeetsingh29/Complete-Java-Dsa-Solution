package Arrays.delete;
import java.util.*;
public class delete {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        System.out.println("Enter the element you Want to Delete:");
        int g=input.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i]==g){
                for(int j=i;j<n-1;j++){
                    arr[j]=arr[j+1];
                }

            }
        }
  System.out.println("After deleting an element from array");  
for(int i=0;i<n-1;i++){
    System.out.println(arr[i]);
}
input.close();
    }
    
}
