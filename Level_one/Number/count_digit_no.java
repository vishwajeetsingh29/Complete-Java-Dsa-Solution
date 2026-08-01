package Level_one.Number;

import java.util.Scanner;
public class count_digit_no {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int a=input.nextInt();
        int arr[]=new int[a];
        int count=0;
         while(a!=0){
            a=a/10;
            count++;

         }
        System.out.println(count);
    }
    
}
