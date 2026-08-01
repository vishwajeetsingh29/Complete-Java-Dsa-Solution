package Conditional;
import java.util.*;
public class ifelse {
    public static void main(String[] args) {
        System.out.println("Enter Marks(0-100)");

    Scanner input= new Scanner(System.in);
    int marks=input.nextInt();
    String grade;

    if(marks>=90 && marks <=100){
        grade="A+";
    }
    else if ( marks >=80){
        grade="A";
    }
    else if(marks >=70){
        grade="B";
    }
    else if (marks >=60){
        grade="C";
    }
    else if(marks >=50){
        grade="D";
    }
    else if (marks >=40){
        grade="E";
    }
    else if (marks >=30){
        grade="fail";
    }
    else if (marks >=20){
        grade="fail";
    }
    else if (marks >=10){
        grade="fail";
    }
    else if (marks >=0){
        grade="fail";
    }
    else{
        System.out.println("Invaild marks Entered! ");
        input.close();
        return;
    }
    System.out.println("Student grade:"+ grade);
    input.close();

}
}