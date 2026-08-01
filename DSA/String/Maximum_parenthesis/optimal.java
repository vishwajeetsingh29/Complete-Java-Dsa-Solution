package DSA.String.Maximum_parenthesis;
import java.util.*;
public class optimal {
    public static int maxDepth(String s){
        int currentdepth=0;
        int maxdepth=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                currentdepth++;
                if(currentdepth>maxdepth){
                    maxdepth=currentdepth;
                }
            }else if(ch==')'){
                currentdepth--;
                
            }
        }
        return maxdepth;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(maxDepth(s));
    }
    
}
