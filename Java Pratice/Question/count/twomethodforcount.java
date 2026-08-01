package Question.count;

public class twomethodforcount {
    public static void main(String[] args) {
            int n=345678;
            int count=String.valueOf(n).length();
            System.out.println(count);
           //3 method
           int counnt=(int)(Math.log10(n))+1;
            System.out.println(counnt);
    }


}