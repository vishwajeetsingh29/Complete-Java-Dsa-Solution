package Arrays.Questions;
import java.util.*;
public class nameinput {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

       System.out.println("Enter the Array:");
       int arr=input.nextInt();
       input.nextLine();
       System.out.println("Enter the Name:");
       String name[]=new String[arr];
       for(int i=0;i<arr;i++){
       name[i]=input.nextLine();

       }
       for(int i=0;i<name.length;i++){
        System.out.println("name"+(i+1)+" is : " + name[i]);
       }
       input.close();
    }
}
