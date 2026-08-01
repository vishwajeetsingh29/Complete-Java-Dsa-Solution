

package loops.dowhiles;
import java.util.*;
//it using do while loops:

public class OnetoN {
    public static void main (String args[]){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the Number");
        int n=input.nextInt();
        int i=0;


        do{
            System.out.println(i);
            i++;
        } while(i<=n);
        input.close();
    }
    
}
