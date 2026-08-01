package Patterns.before_patterns;

public class revmatrixgrid {
    public static void main(String[] args) {
        int rows=7;
        int cols=8;
        for(int i=1;i<=rows;i++){
            for(int j=cols;j>=1;j--){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    
}
