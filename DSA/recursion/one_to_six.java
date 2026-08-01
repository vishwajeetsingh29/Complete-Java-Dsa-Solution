package DSA.recursion;

public class one_to_six {
    public static void printsix(int n){
        if(n==7){
            return;
        }
        System.out.println(n);
        printsix(n+1);
    }
    public static void main(String[] args) {
        int n=1;
        printsix(n);
    }
    
}
