package Level.questions;

import java.util.Scanner;

public class check_leap_year {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int a=input.nextInt();
        if(a%400==0){
            System.out.println("Leap Year ");
        }
        else if(a%100==0){
            System.out.println("Leap year");
        }
        else if(a%4==0){
            System.out.println("Leap Year");
        }
        else{
            System.out.println("Not Leap year");
        }
    }
}
