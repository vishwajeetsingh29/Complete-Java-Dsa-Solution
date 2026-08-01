package Practice;

import java.util.Scanner;
 class AllVariables{
    public static void main (String []agrs){
        Scanner input =new Scanner(System.in);
        int a = input.nextInt();
        System.out.print("Enter an integer (a): ");
        float b = input.nextFloat();
        System.out.print("Enter an float (b): ");
        double c = input.nextDouble();
        System.out.print("Enter an nextDouble (c): ");
        input.nextLine();
        String e =input.nextLine();
       System.out.print("Enter an String (e): ");


       

        System.out.println("\n--- Input Summary ---");
        System.out.println("Integer (a) read: " + a);
        System.out.println("Float (b) read: " + b);
        System.out.println("Double (c) read: " + c);
        System.out.println("String (e) read: " + e);

      input.close();
    }

 }