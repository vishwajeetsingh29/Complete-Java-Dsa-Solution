package Practice;

import java.util.Scanner;

public class hrsTomin {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Minutes:");
        

        int total_mins = input.nextInt();
        int hours = total_mins / 60;
            
        int minutes = hours%60;
        System.out.println(hours+ "Hours" + minutes+"minutes");

        input.close();
    }
   

    
}
