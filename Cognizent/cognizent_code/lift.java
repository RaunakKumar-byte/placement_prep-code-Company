import java.util.*;

public class lift{

    public static  void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int maxWt=sc.nextInt();
        int[] pWt=new int[n];
        for(int i=0;i<n;i++){
            pWt[i]=sc.nextInt();

        }
        Arrays.sort(pWt);
        int sum=0;
        int p=0;
         for(int i=0;i<n;i++){
        if(sum+pWt[i]<=maxWt){
            sum+=pWt[i];
            p++;
        }else{
            break;
        }

        }
        System.out.println(p);
    }
}