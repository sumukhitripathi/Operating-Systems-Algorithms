import java.util.*;
class Processes implements Comparable<Processes>{
    int id;
    int bt;
    int wt;
    int tat;       
    Processes(int id,int bt){
        this.id=id;
        this.bt=bt;
    }
    public int compareTo(Processes other){
        return this.bt-other.bt;
    }
}
class sjf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        List<Processes>processes=new ArrayList<>();        
        for(int i=0;i<n;i++){
            System.out.println("Enter Burst time for process "+(i+1)+" : ");
            int bt=sc.nextInt();
            processes.add(new Processes(i+1,bt));
        }        
        //sort on base of bt
        Collections.sort(processes);
        //calculating wt
        processes.get(0).wt=0;
        for(int i=1;i<n;i++){
            processes.get(i).wt=processes.get(i-1).bt+processes.get(i-1).wt;
        }
        //calculate tat
        for(int i=0;i<n;i++){
            processes.get(i).tat=processes.get(i).bt+processes.get(i).wt;
        }
        //find avg
        float avgTat=0,avgWt=0;
        for(Processes p:processes){
            avgTat+=p.tat;
            avgWt+=p.wt;
        }
        avgTat/=n;
        avgWt/=n;
        //results
        System.out.println("\nProcess\tBurst Time\tWaiting Time\tTurnaround Time");
        for (Processes p : processes) {
            System.out.println("P" + p.id + "\t\t" + p.bt + "\t\t" + p.wt + "\t\t" + p.tat);
        }
        System.out.println("\nAverage Waiting Time = " + avgWt);
        System.out.println("Average Turnaround Time = " + avgTat);
        sc.close();
    }
}