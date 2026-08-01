package Level.loops.Do_While;
import java.util.*;
public class multiplicationtable {
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.println("Enter Number:");
    int n=input.nextInt();
    int i=1;

    do{
        System.out.println(n+"x"+i+"="+(i*n));
        i++;
    }while(i<=10);
}    
}
