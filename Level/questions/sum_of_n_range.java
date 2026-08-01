package Level.questions;

import java.util.Scanner;

public class sum_of_n_range {
    public static void main(String[] args) {
         Scanner input=new Scanner(System.in);
         int start=input.nextInt();
         int end=input.nextInt();
         int sum=0;

         for(int i=start;i<=end;i++){
            sum=sum+i;

         }
         System.out.println(sum);


    }
    
}
