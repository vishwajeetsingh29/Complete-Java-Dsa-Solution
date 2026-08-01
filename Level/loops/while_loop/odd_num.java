package Level.loops.while_loop;

import java.util.Scanner;

public class odd_num {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int i=input.nextInt();
        while (n<=i) {
            if(n%2 !=0){
                System.out.println(n);
            }
            n++;
            
        }
        input.close();
    }
    
}
