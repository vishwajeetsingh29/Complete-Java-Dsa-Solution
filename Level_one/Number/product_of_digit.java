package Level_one.Number;

import java.util.Scanner;

public class product_of_digit {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int product=1;
        for(int i=1;i<n;i++){
            product=product*i;
        }
         product=product*n;
        System.out.println(product);

    }
    
}
