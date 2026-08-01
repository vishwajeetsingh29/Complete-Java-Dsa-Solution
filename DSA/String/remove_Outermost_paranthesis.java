package DSA.String;
import java.util.*;
public class remove_Outermost_paranthesis {
    public String removeOuterParenthesis(String s){
        StringBuilder ans =new StringBuilder();
        int count=0;
        for( char ch: s.toCharArray()){
            if(ch=='('){
                if(count>0){
                    ans.append(ch);

                }
                count++;
            }else{
                count--;
                if(count>0){
                    ans.append(ch);
                }
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String n=sc.nextLine();
        remove_Outermost_paranthesis obj = new remove_Outermost_paranthesis();
        System.out.println(obj.removeOuterParenthesis(n));

        
    }
    
}
