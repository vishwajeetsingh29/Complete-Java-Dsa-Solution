package Level_one.Number;
import java.util.*;
public class grade_system {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the marks");
        int a =input.nextInt();
        if(a >=90 && a <=100){
            System.out.println("Grade O");

        }
        else if(a>=80 && a<=89){
            System.out.println(" Grade A");
        }
         else if(a>=70 && a<=79){
            System.out.println(" Grade A");
        }
         else if(a>=60 && a<=69){
            System.out.println(" Grade A");
        }
         else if(a>=50 && a<=59){
            System.out.println(" Grade A");
        }
         else if(a>=40 && a<=49){
            System.out.println(" Grade A");
        }
          else{
            System.out.println("Fail:");
          }
    }
    
}
