package Practice;
import java.util.*;
public class odd_even {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
         
        if (a%2 ==0){
            System.out.println("Even no");
        }
        else{
            System.out.println("odd no");
        }
        input.close();
    }
}
