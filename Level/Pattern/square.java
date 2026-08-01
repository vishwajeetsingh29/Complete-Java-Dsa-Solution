package Level.Pattern;

public class square {
    public static void square(int n){
        for(int row=1;row<=n;row++){
            for(int col=1;col<=n;col++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        square(5);
    }
    
}
