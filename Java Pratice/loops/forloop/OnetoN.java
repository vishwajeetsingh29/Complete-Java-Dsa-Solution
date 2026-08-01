package loops.forloop;
import java.util.*;

public class OnetoN {
    public static void main(String args[]){
        Scanner input =new Scanner (System.in);
        System.out.println("Enter the Number:");
        int n = input.nextInt();
        for(int i =0;i<=n;i++){
            System.out.println(i);
        }
        input.close();
    }
}
