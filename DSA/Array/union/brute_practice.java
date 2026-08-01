package DSA.Array.union;

import java.util.HashSet;
import java.util.Scanner;

public class brute_practice {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
        int n[]=new int[a];
        int m[]=new int[b];
        for(int i=0;i<n.length;i++){
            n[i]=input.nextInt();
        }
        //sec array
        for(int i=0;i<m.length;i++){
            m[i]=input.nextInt();
        }

        HashSet<Integer> union =new HashSet<>();
        for(int i=0;i<n.length;i++){
            union.add(n[i]);
        }
        for(int i=0;i<m.length;i++){
            union.add(m[i]);
        }
        System.out.println(union);

    }
    
}
