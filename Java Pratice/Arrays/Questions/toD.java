package Arrays.Questions;
import java.util.*;

public class toD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Rows Input:");
        int row = input.nextInt();

        System.out.println("Columns Input:");
        int col = input.nextInt();

        int[][] numbers = new int[row][col];

        // input
        System.out.println("Enter Numbers:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                numbers[i][j] = input.nextInt();
            }
        }

        // output
        System.out.println("Matrix:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }

        // search element
        System.out.println("Enter number to search:");
        int x = input.nextInt();

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (numbers[i][j] == x) {
                    System.out.println("X found at index: (" + i + ", " + j + ")");
                }
            }
        }

        input.close();
    }
}