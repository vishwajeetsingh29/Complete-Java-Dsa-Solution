package Arrays.array_patterns;
import java.util.*;
public class searching {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int arr[]=new int [n];
        
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        int target=input.nextInt();
        int pos=-1;
        for(int i=0;i<n;i++){
            if(arr[i]==target){
                pos=i;
                break;
            }
        }
         if(pos==-1){
            System.out.println("Not found");
         }
            else{
                System.out.println("Found at index: " + pos);
            }
        }


    }
    
