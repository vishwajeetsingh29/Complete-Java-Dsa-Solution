package DSA.Array.union;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

 

public class bruteset {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
        int n[]=new int[a];
        int m[]=new int[b];
        for(int i=0;i<n.length;i++){
            n[i]=input.nextInt();
        }
        for(int i=0;i<m.length;i++){
            m[i]=input.nextInt();
        }

       HashSet<Integer> result =new HashSet<>();
         for(int i=0;i<n.length;i++){
            result.add(n[i]);
         }
         //for second array
         for(int i=0;i<m.length;i++){
            result.add(m[i]);
         }
         System.out.println(result);


    }
}
