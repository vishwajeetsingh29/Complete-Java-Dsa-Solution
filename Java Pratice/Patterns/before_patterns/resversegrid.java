package Patterns.before_patterns;

public class resversegrid {
    
    public static void main(String[] args) {
        int rows=4;
        int cols=4;
        int num=16;
        for(int i=1;i<=rows;i++){
            for(int j=1;j<=cols;j++){
                System.out.print(num + " ");
                num--;
            }
            System.out.println();
        }
    }
    
}

