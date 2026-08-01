package Arrays.Questions;
import java.util.*;

public class nameofarrays {
    public static void main(String[] args) {
        System.out.println("Enter the Name:");
        Scanner input = new Scanner(System.in);
        int list= input.nextInt();
        String arr[]=new String[list];

        //input 
        for(int i=0; i<list;i++){
            arr[i]=input.next();
        }
    
    //output 
    for(int  i=0;i<arr.length;i++){
        System.out.println("name"+ (i+1)+" is: "+arr[i]);
    }
input.close();
}
}
