package Practice;

import java.util.*;
 class Square{
	public static void main (String[] args) 
	{
		
     Scanner input= new Scanner(System.in);
     System.out.print("Enter a number: ");
     
     int x = input.nextInt();
     if (x>= 1 && x<=5){
     int Sqr=x*x;
     System.out.println("Square of Number "+ x + " is: " + Sqr);
     }
     else{
     System.out.println("Please enter the number between 1 to 5");
     input.close();
	}
}
    }



