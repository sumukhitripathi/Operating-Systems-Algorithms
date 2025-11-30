class fcfs {
   static void findTat(int[]process,int n,int[]bt,int[]wt,int[]tat){
       for(int i=0;i<n;i++){
           tat[i]=bt[i]+wt[i];
       }
   }
   static void findWaitingTime(int[]process,int n,int[]bt,int[]wt){
       wt[0]=0;
       for(int i=1;i<n;i++){
           wt[i]=bt[i-1]+wt[i-1];           
       }
   }
   static void findavgTime(int[]process,int n,int[]bt){
       int wt[] = new int[n], tat[] = new int[n];
       findWaitingTime(process,n,bt,wt);
       findTat(process,n,bt,wt,tat);
       float avgTat=0;
       float avgWt=0;
       float stat=0;
       float swt=0;
       System.out.print("Process BT     WT     TAT");
       System.out.printf("\n");
       for(int i=0;i<n;i++){
           stat+=tat[i];
           swt+=wt[i];
           System.out.printf(" %d ", (i + 1));
           System.out.printf("     %d ", bt[i]);
           System.out.printf("     %d", wt[i]);
           System.out.printf("     %d\n", tat[i]);
       }
       avgTat=(float)stat/n;
       avgWt=(float)swt/n;       
       System.out.printf("Average waiting time = %f", avgWt);
       System.out.printf("\n");
       System.out.printf("Average turn around time = %f ", avgTat);       
   }
   public static void main(String[] args) {
       int[]process={1,2,3};
       int n=process.length;
       int[]bt={10,5,8};
       findavgTime(process,n,bt);       
   }
}