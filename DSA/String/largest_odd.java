package DSA.String;
import java.util.*;

public class largest_odd {
    public String largest_odd(String num){
        for(int i=num.length()-1;i>=0;i--){
            char ch=num.charAt(i);
            if((ch-'0')%2!=0){
                return num.substring(0,i+1);
            }
        }
        return "";
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String num=sc.nextLine();
         largest_odd obj =new largest_odd();
        System.out.println(obj.largest_odd(num));
    }
    
}
 