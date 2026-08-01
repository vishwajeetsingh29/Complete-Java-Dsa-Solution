package DSA.String.rotate;

import java.util.Scanner;

public class optimal {
    public static boolean rotate(String s, String goal){
        if(s.length()!=goal.length()){
            return false;
        }
        return (s+s).contains(s);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String goal=sc.nextLine();
        System.out.println(rotate(s, goal));
    }
    
}
