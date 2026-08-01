package Level_one.Number;
import java.util.*;
public class voting_system {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);

        //name 
      System.out.println("Enter the Name:");
       String name =input.nextLine();


        System.out.println("Enter the age:");
        int age=input.nextInt();

    
       //Voter id
       System.out.println("Enter Your voter ID:");
       int voterID=input.nextInt();
       
        
       System.out.println("\n----VOTING STATUS---");

       //validation
        if (age < 0){
            System.out.println("Invaild age Entered");
        }
        else if(age>=18){
            System.out.println("Name :" +name);
            System.out.println("VoterID : " +voterID);
            System.out.println("Status : Eligible to vote" );
        }
        else{
            System.out.println("Name :" +name);
            System.out.println("VoterID : " +voterID);
            System.out.println("Status : Not Eligible to vote" );

        }
        input.close();
    }
    
}
