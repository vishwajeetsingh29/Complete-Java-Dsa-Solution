package DSA.recursion;

public class reverse_array {

    public static void rev(int arr[], int start, int end) {
        // base case
        if (start >= end) {
            return;
        }

        // swap
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        // recursive call
        rev(arr, start + 1, end - 1);
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};

        rev(arr, 0, arr.length - 1);

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}