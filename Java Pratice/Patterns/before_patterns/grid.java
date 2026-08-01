package Patterns.before_patterns;

public class grid {
    public static void main(String[] args) {
        int rows=3;
        int cols=5;

        for(int i=1;i<=rows;i++){
            for(int j=1;j<=cols;j++){
                System.out.print(j+ " ");

            }
            System.out.println();
        }
    }
    
}
