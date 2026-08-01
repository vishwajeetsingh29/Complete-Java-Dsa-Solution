package Level_one.Number;
import java.util.*;
public class product_of_num {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int num=input.nextInt();
        int product=1;
        while(num>0){
            int lastdigit=num%10;
            product=product*lastdigit;
            num=num/10;
        }
        System.out.println("product of digits"+ product);
        input.close();
    }
    
}
