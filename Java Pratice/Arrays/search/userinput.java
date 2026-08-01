package Arrays.search;
 import java.util.*;

 public class userinput {
    public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.println("Enter the size of array");
    int num=input.nextInt();
    int arr[]=new int[num]; 

     System.out.print("Enter the Element");
    for(int i=0;i<arr.length;i++){
        arr[i]=input.nextInt();
    }
     
     System.out.println("Enter the Element YOu want to Search");
     int  search=input.nextInt();
     boolean found=false;

     for(int i=0;i<arr.length;i++){
        if (arr[i]==search) {
            System.out.println("Element Found at position: " + i);
            found=true;
        
            
        }
        else{
            System.out.println("Element Not Found  at : "+i+"position");
            
        }
    }
    input.close();

    }
}