package os;
import java.util.*;
public class priority_scheduling {
     
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] bt = new int[n];
        int[] pr = new int[n];
        Integer[] idx = new Integer[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Burst Time P" + (i+1) + ": ");
            bt[i] = sc.nextInt();
            System.out.print("Priority P" + (i+1) + ": ");
            pr[i] = sc.nextInt();
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) -> pr[a] - pr[b]);

        int time = 0;
        for (int i : idx) {
            System.out.println("P" + (i+1) + " WT=" + time + " TAT=" + (time + bt[i]));
            time += bt[i];
        }
    }
}





