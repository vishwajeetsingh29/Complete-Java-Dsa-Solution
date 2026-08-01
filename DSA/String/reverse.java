package DSA.String;
import java.util.*;
public class reverse {
    public static String reverseEachWord(String s){
        String[] words=s.split(" ");
        StringBuilder ans =new StringBuilder();

        for(String word:words){
            StringBuilder temp= new StringBuilder(word);
            ans.append(temp.reverse().append(" "));
        }
        return ans.toString().trim();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String n=sc.nextLine();
        System.out.println(reverseEachWord("L love Java"));
    }
}
