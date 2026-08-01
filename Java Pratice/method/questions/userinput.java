package method.questions;
import java.util.*;
public class userinput {
public static int add(int a, int b){
    return a+b;
}
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    int a=input.nextInt();
    int b=input.nextInt();
    int result=add(a, b);
    System.out.println(result);
}
}
