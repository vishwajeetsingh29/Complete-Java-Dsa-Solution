package Level.loops.while_loop;

import java.util.Scanner;

public class wap_to_printnum {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int n=input.nextInt();

        while(n<=10){
            System.out.println(n);
            n++;
            
        }
        input.close();
    }
    
}
