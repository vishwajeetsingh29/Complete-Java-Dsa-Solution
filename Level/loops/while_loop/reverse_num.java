package Level.loops.while_loop;
import java.util.*;
public class reverse_num {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int rev=0;
        while(n>0){
            int lastdigit =n%10;
            rev=rev*10 +lastdigit;
            n=n/10;
        }
        System.out.println("reverse_num:"+rev);
        input.close();
      
    }
    
}
