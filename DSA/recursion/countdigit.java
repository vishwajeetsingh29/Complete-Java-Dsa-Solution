package DSA.recursion;

public class countdigit {
public static int digit(int n){
    if(n==0){
        return 0;
    }
    return 1 +digit(n/10);
}    
public static void main(String[] args) {
    int a=digit(12345);
    System.out.println(a);
}
}
