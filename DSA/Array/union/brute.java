package DSA.Array.union;

import java.util.ArrayList;
import java.util.Scanner;

public class brute {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int m=input.nextInt();
        int a[]=  new int[n];
        int b[]= new int [m];
        for(int i=0;i<n;i++){
            a[i]=input.nextInt();
        }
        for(int i=0;i<m;i++){
            b[i]=input.nextInt();
        }
          ArrayList<Integer> result=new ArrayList<>();
          
        
    for(int num:a){
        result.add(num);

    }
    for(int num:b){
        result.add(num);
    }
    ArrayList<Integer> unique =new ArrayList<>();
    for(int num:result){
        if(!unique.contains(num)){
            unique.add(num);
        }
    }
System.out.println(unique);
    }
  
}
