package Level.loops.while_loop;

import java.util.Scanner;

public class sum_of_natural_formula {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int sum=n*(n+1)/2;
        System.out.println("Sum=" + sum);
    }
    
}
