package Level.questions;

import java.util.Scanner;

public class greatest_of_two {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
        
        if(a>=b){
            System.out.println("A is greater");
        }
        else if(b>a){
            System.out.println("b is greater then a");
        }
        else {
            System.out.println("a equal");
        }
        
    }
    
}
