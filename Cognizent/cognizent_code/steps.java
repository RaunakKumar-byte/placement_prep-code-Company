import java.util.*;



public class steps{

    public static int maze(int s,int[] a){
        int n=a.length;
        boolean[] visited=new boolean[n];
        int pos=s;
        boolean right=true;

        while(true){
            if(visited[pos]){
                return -1;
            }
            visited[pos]=true;
            int steps=a[pos];

            int next;
            if(right){
                next=pos+steps;
            }else{
                next=pos-steps;
            }

            if(next<0 || next>=n){
                return a[pos];
            }
            pos=next;
            right=!right;
        }
    }
    

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int s=sc.nextInt();

        int n=sc.nextInt();
        int[] steps=new int[n];
        for(int i=0;i<n;i++){
            steps[i]=sc.nextInt();
        }



        
    }
}