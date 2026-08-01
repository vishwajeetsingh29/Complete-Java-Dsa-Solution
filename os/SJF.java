package os;
import java.util.*;
public class SJF {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] bt = new int[n];
        Integer[] idx = new Integer[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Burst Time for P" + (i+1) + ": ");
            bt[i] = sc.nextInt();
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) -> bt[a] - bt[b]);

        int time = 0;
        for (int i : idx) {
            System.out.println("P" + (i+1) + " WT=" + time + " TAT=" + (time + bt[i]));
            time += bt[i];
        }
    }

}
