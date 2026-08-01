
import java.util.*;
public class rotate_String {
    public static boolean rotate_String(String s,String goal){
        if(s.length()!=goal.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            if(s.equals(goal)){
                return true;
            }
            char first=s.charAt(0);
            s=s.substring(1);


            StringBuilder sb=new StringBuilder(s);
            sb.append(first);
            s=sb.toString();
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String goal=sc.nextLine();
        System.out.println(rotate_String(s,goal));

    }
    
}
