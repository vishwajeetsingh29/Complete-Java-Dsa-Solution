package Practice;

import java.util.*;
public class calculator {
    public static void main(String[] args) {
        System.out.println("Do Calculation");
        Scanner input= new Scanner(System.in);
         double a = input.nextInt();
         double b = input.nextInt();

         double add= a+b;
         double subs= a-b;
         double multi=a*b;
         double div = a/b;
         double mod= a%b;

         System.out.println("add: " + add);
          System.out.println("subs: " + subs);
           System.out.println("multi: " + multi);
            System.out.println("div: " + div);
             System.out.println("mod: " + mod);

input.close();

        
    }
    
}
