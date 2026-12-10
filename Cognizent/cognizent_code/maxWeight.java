import java.util.*;

public class maxWeight{

   
   public static int MaxPeople(int x,int[] arr){
    int n=arr.length;

    Arrays.sort(arr);
    int count=0;
    int wt=0;
    for(int i=0;i<n;i++){
        if(wt+arr[i]<=x){
            count++;
            wt+=arr[i];
        }else{
            break;
        }
        
    }
    return count;
   }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int x=sc.nextInt();
        int n=sc.nextInt();
        String[] w=new String[n];

        for(int i=0;i<n;i++){
            w[i]=sc.next();
        }
    
   

    }
}