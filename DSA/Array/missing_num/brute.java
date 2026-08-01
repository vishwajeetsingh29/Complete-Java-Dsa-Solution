package DSA.Array.missing_num;

import java.util.Scanner;

public class brute{

    // Function to find missing number
    public static int missing_Number(int arr[]) {
 
        int n = arr.length;
        for (int i = 0; i <= n; i++) {
            boolean found =  false;
            for (int j = 0; j < n; j++) {
                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter size: ");
        int a = input.nextInt();
        int arr[] = new int[a];
        System.out.println("Enter elements:");
        for (int i = 0 ; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }
        int result = missing_Number(arr);
        System.out.println("Missing Number is: " + result);
    }
}