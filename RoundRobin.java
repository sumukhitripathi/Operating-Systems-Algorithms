import java.util.*;
class Process {
    int pid, at, bt, remaining, ct, tat, wt;
    Process(int pid, int at, int bt) {
        this.pid = pid;
        this.at = at;
        this.bt = bt;
        this.remaining = bt;
    }
}
public class RoundRobin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();
        Process[] p = new Process[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter AT and BT for P" + (i+1) + ": ");
            int at = sc.nextInt(), bt = sc.nextInt();
            p[i] = new Process(i+1, at, bt);
        }
        Queue<Process> q = new LinkedList<>();
        int time = 0, completed = 0;
        boolean[] visited = new boolean[n];
        while (completed < n) {
            for (int i = 0; i < n; i++) {
                if (!visited[i] && p[i].at <= time) {
                    q.add(p[i]);
                    visited[i] = true;
                }
            }
            if (q.isEmpty()) {
                time++; // CPU idle
                continue;
            }
            Process cur = q.poll();
            int exec = Math.min(tq, cur.remaining);
            cur.remaining -= exec;
            time += exec;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && p[i].at <= time) {
                    q.add(p[i]);
                    visited[i] = true;
                }
            }
            if (cur.remaining > 0) {
                q.add(cur);
            } else {
                cur.ct = time;
                cur.tat = cur.ct - cur.at;
                cur.wt = cur.tat - cur.bt;
                completed++;
            }
        }
        double avgWT = 0, avgTAT = 0;
        System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT");
        for (Process pr : p) {
            System.out.println(pr.pid+"\t"+pr.at+"\t"+pr.bt+"\t"+pr.ct+"\t"+pr.tat+"\t"+pr.wt);
            avgWT += pr.wt;
            avgTAT += pr.tat;
        }
        System.out.printf("\nAverage WT = %.2f", avgWT/n);
        System.out.printf("\nAverage TAT = %.2f", avgTAT/n);
        sc.close();
    }
}