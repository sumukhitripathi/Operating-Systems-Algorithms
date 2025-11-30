import java.util.*;
class BankersAlgo {
   public static void main(String args[]) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter number of processes: ");
       int n = sc.nextInt();
       System.out.print("Enter number of resources: ");
       int r = sc.nextInt();
       int[][] alloc = new int[n][r];
       int[][] max = new int[n][r];
       int[][] need = new int[n][r];
       int[] avail = new int[r];
       int[] f = new int[n];
       int[] ans = new int[n];
       int ind = 0;
       System.out.println("Enter Allocation Matrix:");
       for (int i = 0; i < n; i++) {
           System.out.print("P" + i + ": ");
           for (int j = 0; j < r; j++) {
               alloc[i][j] = sc.nextInt();
           }
       }
       System.out.println("Enter Maximum Matrix:");
       for (int i = 0; i < n; i++) {
           System.out.print("P" + i + ": ");
           for (int j = 0; j < r; j++) {
               max[i][j] = sc.nextInt();
           }
       }
       System.out.println("Enter Available Resources:");
       for (int i = 0; i < r; i++) {
           avail[i] = sc.nextInt();
       }
       for (int i = 0; i < n; i++) {
           for (int j = 0; j < r; j++) {
               need[i][j] = max[i][j] - alloc[i][j];
           }
       }
       for (int k = 0; k < n; k++) {
           for (int i = 0; i < n; i++) {
               if (f[i] == 0) {
                   int flag = 0;
                   for (int j = 0; j < r; j++) {
                       if (need[i][j] > avail[j]) {
                           flag = 1;
                           break;
                       }
                   }
                   if (flag == 0) {
                       ans[ind++] = i;
                       for (int y = 0; y < r; y++) {
                           avail[y] += alloc[i][y];
                       }
                       f[i] = 1;
                   }
               }
           }
       }
       boolean safe = true;
       for (int i = 0; i < n; i++) {
           if (f[i] == 0) {
               safe = false;
               break;
           }
       }
       if (safe) {
           System.out.print("\nSAFE state.\nSafe Sequence: ");
           for (int i = 0; i < n - 1; i++) {
               System.out.print("P" + ans[i] + " -> ");
           }
           System.out.println("P" + ans[n - 1]);
       } else {
           System.out.println("\nUNSAFE state. No safe sequence exists.");
       }
       sc.close();
   }
}