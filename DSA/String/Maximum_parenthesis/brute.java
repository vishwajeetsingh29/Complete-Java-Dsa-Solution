package DSA.String.Maximum_parenthesis;
import java.util.*;
public class brute {
    public static int maxdeth(String s){
         int maxdepth=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                int depth=0;
            
            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                if(ch=='('){
                    depth++;
                    if(depth>maxdepth){
                        maxdepth=depth;
                    }
                }else if(ch==')'){
                    depth--;
                }
            }
        }
    }
 return maxdepth;
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    System.out.println(maxdeth(s));
}
}
