package Arrays.Questions;
import java.util.*;             

public class userarr {
    public static void main(String[] args) {
        System.out.println("Enter a Array Element:");
        Scanner input=new Scanner(System.in);
        int elements=input.nextInt();
        int arr[]=new int[elements];
        //for loop for input 
        for(int i =0; i<elements;i++){
            arr[i]=input.nextInt();
        }
        //for loop for output
        for (int i =0; i<elements;i++){
            System.out.println(arr[i]);
        }

input.close();
    }
 }
