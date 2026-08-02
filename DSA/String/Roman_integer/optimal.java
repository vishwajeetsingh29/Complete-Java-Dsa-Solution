package DSA.String.Roman_integer;

import java.util.HashMap;
import java.util.Scanner;

public class optimal {
    public static int Roman_integer(String s){
        HashMap<Character,Integer>map=new HashMap<>();
        map.put('I', 1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        int result=0;

        for(int i=0;i<s.length();i++){
           int currentval=map.get(s.charAt(i));
           if( i<s.length()-1 && currentval<map.get(s.charAt(i+1))){
            result =result-currentval;     
        }else{
            result=result+currentval;
        }
        }
        return result;
        
    }
        
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(Roman_integer(s));
    }
}
