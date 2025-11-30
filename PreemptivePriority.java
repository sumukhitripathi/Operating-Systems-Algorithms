import java.util.Scanner;
class Process {
    int pid, at, bt, remaining, pri;
    int ct, tat, wt, rt;
    boolean completed = false;
    Process(int pid, int at, int bt, int pri) {
        this.pid = pid;
        this.at = at;
        this.bt = bt;
        this.remaining = bt;
        this.pri = pri;
        this.rt = -1;
    }
}
public class PreemptivePriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        Process[] p = new Process[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter AT, BT, Priority for P" + (i+1) + ": ");
            int at = sc.nextInt(), bt = sc.nextInt(), pri = sc.nextInt();
            p[i] = new Process(i+1, at, bt, pri);
        }
        int time = 0, completed = 0;
        while (completed < n) {
            int idx = -1, bestPri = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (p[i].at <= time && !p[i].completed) {
                    if (p[i].pri < bestPri) {
                        bestPri = p[i].pri;
                        idx = i;
                    }
                }
            }
            if (idx == -1) {
                time++;
                continue;
            }
            if (p[idx].rt == -1) {
                p[idx].rt = time - p[idx].at;
            }
            p[idx].remaining--;
            time++;
            if (p[idx].remaining == 0) {
                p[idx].completed = true;
                completed++;
                p[idx].ct = time;
                p[idx].tat = p[idx].ct - p[idx].at;
                p[idx].wt = p[idx].tat - p[idx].bt;
            }
        }
        System.out.println("\nPID\tAT\tBT\tPRI\tCT\tTAT\tWT\tRT");
        double avgWT=0, avgTAT=0, avgRT=0;
        for (Process pr : p) {
            System.out.println(pr.pid+"\t"+pr.at+"\t"+pr.bt+"\t"+pr.pri+"\t"+
                               pr.ct+"\t"+pr.tat+"\t"+pr.wt+"\t"+pr.rt);
            avgWT += pr.wt;
            avgTAT += pr.tat;
            avgRT += pr.rt;
        }
        System.out.printf("\nAverage WT = %.2f", avgWT/n);
        System.out.printf("\nAverage TAT = %.2f", avgTAT/n);
        System.out.printf("\nAverage RT = %.2f", avgRT/n);
        sc.close();
    }
}