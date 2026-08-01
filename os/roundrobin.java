package os;
 import java.util.*;
public class roundrobin {
   
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of processes
        int[] bt = new int[n], rem = new int[n], wt = new int[n];

        for (int i = 0; i < n; i++) {
            bt[i] = sc.nextInt();
            rem[i] = bt[i];
        }

        int tq = sc.nextInt(); // time quantum
        int time = 0;

        while (true) {
            boolean done = true;

            for (int i = 0; i < n; i++) {
                if (rem[i] > 0) {
                    done = false;

                    if (rem[i] > tq) {
                        time += tq;
                        rem[i] -= tq;
                    } else {
                        time += rem[i];
                        wt[i] = time - bt[i];
                        rem[i] = 0;
                    }
                }
            }

            if (done) break;
        }

        System.out.println("P WT TAT");
        for (int i = 0; i < n; i++)
            System.out.println((i+1) + " " + wt[i] + " " + (bt[i] + wt[i]));
    }
}
