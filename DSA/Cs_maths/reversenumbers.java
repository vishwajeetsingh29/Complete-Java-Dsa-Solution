package DSA.Cs_maths;
import java.util.*;
public class reversenumbers {
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    int num=input.nextInt();
    int rev=0;
    while(num!=0){
        int digit=num%10;
        rev=rev*10+digit;
        num=num/10;

    }
    System.out.println(rev);
}
}
