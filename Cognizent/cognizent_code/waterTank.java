import java.util.*;

public class waterTank{

    public static int index(String[] tanks){
        int idx=-1;
        int n=tanks.length;
        for(int i=0;i<n;i++){
            int ls=0;
            int j=i-1;
            while(j>=0){
                
                
                ls+=Integer.parseInt(tanks[j].subString(2));
                
                j--;
            }
            int rs=0;
            int k=i+1;
            while(k<n){
                
                
                    rs+=Integer.parseInt(tanks[k].subString(2));
                
                k++;
            }
            int current=Integer.parseInt(tanks[i].subString(2));
            if(ls==current+rs){
                idx=i;
                break;
            }
        }
        return idx;
    }



     public static int M2index(String[] tanks){
        int idx=-1;
        int n=tanks.length;
        int[] values=new int[n];

        for(int i=0;i<n;i++){
            values[i]=tanks[i].charAt(2)-'0';

        }

        int ts=0;
        for(int i=0;i<n;i++){
            ts+=values[i];
        }
        int ls=0;
        for(int i=0;i<n;i++){
            int rs=ts-ls-values[i];
            if(ls==values[i]+rs){
                return i;
            }
            ls+=values[i];
        }
    return -1;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        String[] tanks=new String[n];
        for(int i=0;i<n;i++){
            tanks[i]=sc.next();
        }

        
    }
}