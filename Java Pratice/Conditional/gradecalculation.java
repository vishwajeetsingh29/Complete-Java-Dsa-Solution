package Conditional;

import java.util.Scanner;

public class gradecalculation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
    int marks []=new int[6];
    float total=0, avg;
    for(int i =0;i<6;i++){
        System.out.println("Enter the Marks of Subject"+(i+1)+":");
        marks[i]=input.nextInt();
        total=total+marks[i];

    }
    avg=total/6;
     String grade = "Not Assigned";
    if (avg>=90 && avg<=100) {
       grade="O";
        
    }
    else if(avg >= 80){
     grade="A";
    }
    else if(avg >= 70){
     grade=" B";
    }
    else if(avg >= 60){
     grade="C";
    }
    else if(avg >= 50){
     grade="D";
    }
    else if(avg >= 40){
     grade="E";
    }
    else {
     grade="Fail";
    }
    System.out.println("\n Total Marks:"+ total);
    System.out.println("Average Percentage: "+ avg+"%");
    System.out.println("Student grade is:" + grade );
input.close();

}
}