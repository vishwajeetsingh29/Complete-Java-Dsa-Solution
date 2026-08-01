package DSA.recursion.basic;

public class onetoN {
     static void test(int n){
        if(n==0){
            return;
        }
        System.out.println("A" +n);
        test(n-1);
        System.out.println("B"+n);
    }
    public static void main(String[] args) {
        int n=3;
        test(n);
    }
}
