package Practice;

import java.util.Scanner;

public class condition {
    public static void main(String[]args){
        System.out.println("enter your Age:");
        Scanner input= new Scanner(System.in);
        int age=input.nextInt();
        if(age>18){
        System.out.println("Adult");
        }
        else {
        System.out.println("Not adult");

    }
    input.close();
}
}

