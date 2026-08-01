package Questions;
import java.util.*;
public class submarks {
    public static void main(String[] args) {
       System.out.println("Enter Number:");
        Scanner input =new Scanner(System.in);
        int i ;
        do {
            System.out.println("\nEnter 1 to input student's marks");
            System.out.println("Enter 0 to stop the Program");
            System.out.println("Your need");
            i = input.nextInt();
            if (i==1){
                System.out.println("Enter the student marks (out of 100):");
                int marks=input.nextInt();
                if ( marks >=90   && marks <=100)
                {
                    System.out.println("this is good");
                }
                    else if (marks >=60&& marks <=89) 
                    {System.out.println("this is also good");
                    }

                    else if (marks >= 10 && marks <=59)
                    {System.out.println("this is also good ");}

                    else {
                        System.out.println("invalid marks. Please enter a value between ");
                    }
                }
            }
            while(i !=0);
            System.out.println("stoping the program. Remmber the effort matter most!");
        input.close();
          
     }

    
}