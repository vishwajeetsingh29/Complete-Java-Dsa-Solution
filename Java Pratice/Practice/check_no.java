package Practice;

import java.util.*;
public class check_no {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int a, b;
        System.out.println("Enter A :");
        a =input.nextInt();
        System.out.println("Enter B :");
        b=input.nextInt();
        if (a == b){
            System.out.println("Equal");

        }
        else{
        if (a>b) {
            System.out.println("A greater");
            
        } else {
            System.out.println("A lesser");
            
        }
    }
        input.close();
    }
    
}
