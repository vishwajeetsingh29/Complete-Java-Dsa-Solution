package loops.While;
import java.util.*;
public class OnetoN {
    public static void main(String[] args) {
        System.out.println("Enter the number :");
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int i=0;
        while (i<=n) {
            System.out.println(i);
            i++;
        }
input.close();
    }
    
}
