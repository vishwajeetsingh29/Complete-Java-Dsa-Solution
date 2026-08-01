package Level.loops.while_loop;

import java.util.Scanner;

public class table {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int i=0;
        
        while(i<=10){
            System.out.println(n+"X" + i + " ="+(n*i));
            i++;     
            }
        }
    }

