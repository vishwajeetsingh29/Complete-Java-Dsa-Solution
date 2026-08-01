package DSA.Cs_maths.GCD;

import java.util.Scanner;

public class gcd {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
        while(a!=b){
            if(a>b){
                a=a-b;
            }
            else{
                b=b-a;
            }
        }
        System.out.println("GCD/ HCF = " + a);
        input.close();
    }
    
}
