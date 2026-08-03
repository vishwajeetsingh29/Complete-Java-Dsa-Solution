package DSA.String.string_integer;
import java.util.*;
public class atoi {
 public static int atoi(String s){
    int i=0;
    while(i<s.length() && s.charAt(i)==' '){
        i++;
    }
    
    int sign =1;
    if(i<s.length() && s.charAt(i)=='-'){
        sign=-1;
        i++;
    }else if(i<s.length() &&s.charAt(i)=='+'){
        i++;
    }
    int result=0;
    while(i<s.length() && Character.isDigit(s.charAt(i))){
        int digit=s.charAt(i)-'0';
        result=result*10+digit;
        i++;
    }
    return sign *result;
 }
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    System.out.println(atoi(s));
 }
}