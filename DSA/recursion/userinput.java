package DSA.recursion;
import java.util.*;
public class userinput {
    public static void printnos(int n,int num){
        if(n>num){
            return;
        }
        System.out.println(n);
        printnos(n+1, num);

    }
     public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        int n=1;
        printnos(n,num);
    }
}
