package Level_one.Number;

import java.util.Scanner;

public class N_days {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String [] days={
            "Sunday", "monday", "Tuesday", "Wednesday", "Thursday", "Friday", " Saturday"
        };
        int d=input.nextInt();
        int n=input.nextInt();
      int result=(d-n + 7+7)%7;
      System.out.println("Day index:"+result);
      System.out.println("Day name:"+days[result]);
    }
    
}
