import java.util.*;
class ContMemoryAlgos {
   static void firstFit(int blockSize[], int m, int processSize[], int n) {
       int allocated[] = new int[n];
       Arrays.fill(allocated, -1);
       for (int i = 0; i < n; i++) {
           for (int j = 0; j < m; j++) {
               if (blockSize[j] >= processSize[i]) {
                   allocated[i] = j; 
                   blockSize[j] -= processSize[i];
                   break;
               }
           }
       }
       printAllocation(allocated, blockSize, n, m, "First Fit");
   }  
   static void bestFit(int blockSize[], int m, int processSize[], int n) {
       int allocated[] = new int[n];
       Arrays.fill(allocated, -1);
       for (int i = 0; i < n; i++) {
           int bestIdx = -1;
           for (int j = 0; j < m; j++) {
               if (blockSize[j] >= processSize[i]) {
                   if (bestIdx == -1 || blockSize[bestIdx] > blockSize[j]) {
                       bestIdx = j;
                   }
               }
           }
           if (bestIdx != -1) {
               allocated[i] = bestIdx;
               blockSize[bestIdx] -= processSize[i]; 
           }
       }
       printAllocation(allocated, blockSize, n, m, "Best Fit");
   }
   static void worstFit(int blockSize[], int m, int processSize[], int n) {
       int allocated[] = new int[n];
       Arrays.fill(allocated, -1);
       for (int i = 0; i < n; i++) {
           int worstIdx = -1; 
           for (int j = 0; j < m; j++) {
               if (blockSize[j] >= processSize[i]) {
                   if (worstIdx == -1 || blockSize[worstIdx] < blockSize[j]) {
                       worstIdx = j;
                   }
               }
           }
           if (worstIdx != -1) {
               allocated[i] = worstIdx;
               blockSize[worstIdx] -= processSize[i];
           }
       }
       printAllocation(allocated, blockSize, n, m, "Worst Fit");
   }
   static void printAllocation(int allocated[], int blockSize[], int n, int m, String algoName) {
       System.out.println("\n" + algoName + " Allocation:");

       for (int i = 0; i < n; i++) {
           if (allocated[i] != -1) {
               System.out.println("Process " + (i + 1) + " allocated to Block " + (allocated[i] + 1));
           } else {
               System.out.println("Process " + (i + 1) + " not allocated.");
           }
       }
       System.out.println("\nRemaining Block Sizes:");
       for (int i = 0; i < m; i++) {
           System.out.println("Block " + (i + 1) + " size remaining: " + blockSize[i]);
       }
   }
}
class ContMemoryAlgosMain {
   public static void main(String args[]) {
       int blockSize[] = {100, 500, 200};
       int processSize[] = {212, 417, 112, 426};
       int m = blockSize.length;
       int n = processSize.length; 
       ContMemoryAlgos.firstFit(blockSize.clone(), m, processSize, n);
       ContMemoryAlgos.bestFit(blockSize.clone(), m, processSize, n);
       ContMemoryAlgos.worstFit(blockSize.clone(), m, processSize, n);
   }
}