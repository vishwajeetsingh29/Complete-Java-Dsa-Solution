package Patterns.before_patterns;
import java.util.*;
public class onetohundred {
    public static void main(String[] args) {
        System.out.println("Enter the Number:");
    Scanner input =new Scanner(System.in);
        int n=input.nextInt();
        for(int i=0;i<=n;i++){
                     if(i%2==0){
         System.out.println("Even NUmbers:"+ i);

                     }
                 
        
        else{
            System.out.println("Odd NUmbers:"+i);
        }

        }
        input.close();
    }
}

