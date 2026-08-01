package Level.questions;

import java.util.Scanner;

public class sum_of_three_n {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int sum=0;
        for(int i=0;i<=3;i++){
            sum=sum+i;
        }
        System.out.println(sum);

        



    }
    
}
