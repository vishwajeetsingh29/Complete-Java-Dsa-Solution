package Patterns;
import java.util.*;
public class starpattern {
    public static void main(String[] args) {
        System.out.println("Enter Number to print Star:");
        
    Scanner input= new Scanner(System.in);
    int n=input.nextInt();
    int m=input.nextInt();

  for (int i=1; i<=n; i++){
    for (int j = 1; j<=m; j++){
    System.out.print("*");
}
System.out.println();
}
input.close();
}
}





















