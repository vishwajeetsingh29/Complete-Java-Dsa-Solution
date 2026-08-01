package os;
import java.util.*;
public class FIFO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of pages: ");
        int n = sc.nextInt();

        int[] pages = new int[n];
        System.out.println("Enter page reference string:");
        for (int i = 0; i < n; i++)
            pages[i] = sc.nextInt();

        System.out.print("Enter frame size: ");
        int f = sc.nextInt();

        Queue<Integer> q = new LinkedList<>();
        int faults = 0;

        for (int p : pages) {
            if (!q.contains(p)) {
                if (q.size() == f)
                    q.poll();
                q.add(p);
                faults++;
            }
        }

        System.out.println("Page Faults: " + faults);
    }

    
}
