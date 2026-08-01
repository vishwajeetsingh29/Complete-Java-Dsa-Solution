
package DSA.String.vaild_anagram;

import java.util.Scanner;

public class optimal {
    public static boolean vaild_anagram(String s, String t){
        if(s.length() !=t.length()){
            return false;
        }
        int freq[]= new int [26];

         for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
         }
         for(int i=0;i<t.length();i++){
             freq[t.charAt(i)-'a']--;
         }
         for(int i=0;i<26;i++){
            if(freq[i] !=0){
                return false;

            }
         }
         return true;

    }
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    String t=sc.nextLine();
    System.out.println(vaild_anagram(s, t));
}
}

