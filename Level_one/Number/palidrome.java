package Level_one.Number;

import java.util.Scanner;

public class palidrome {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int x=input.nextInt();
        int original=x;
        int rev=0;
        while(x>0){
            int d=x%10;
            rev=rev*10+ d;
            x=x/10;
        }
         if(original==rev){
            System.out.println("Plaindrome");
        }
        else{
            System.out.println("not palidrome:");
        }
    }
    
}
