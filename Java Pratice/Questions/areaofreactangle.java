package Questions;
import java.util.*;
public class areaofreactangle {
    public static void main (String []args){
        System.out.println("Enter the Area:");
         System.out.println("length:");
     Scanner input = new  Scanner  (System.in);
     float area, length, breadth;
      length=input.nextFloat();
     System.out.println("Enter the breadth:");
      breadth=input.nextFloat();
     area= length *breadth;
     System.out.println("Total area of reactangle "+area);

     input.close();


    }

}
