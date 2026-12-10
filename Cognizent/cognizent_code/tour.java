import java.util.*;

public class tour{

    public static int minCar(int n,int[] t,int[] c){
            int summ=0;

        for(int i=0;i<n;i++){
            if(t[i]<=2){
                t[i]=0;
                c[i]=0;
            }
            summ+=t[i];
        }
        int minc=0;
        Arrays.sort(c);
        
        int seat=0;
        int nc=0;
         for(int i=n-1;i>=0;i--){
            if(summ<=0){
                return nc;
            }
            summ=summ-c[i];
            nc++;
        }
        if(summ>0){
            return -1;
        }
        return nc;
    }


    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        int[] t=new int[n];
        int[] c=new int[n];

           for(int i=0;i<n;i++){
           t[i]=sc.nextInt();
        }
         for(int i=0;i<n;i++){
           c[i]=sc.nextInt();
        }
        System.out.println(minCar(n,t,c));
    }
}