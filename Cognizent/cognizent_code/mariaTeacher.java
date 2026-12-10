import java.util.*;

public class PalindromicStringCount{


        public static int helper(int m,int x){
           
           int[] arr=new int[m];
           for(int i=0;i<m;i++){
            arr[i]=i+1;
           }
           int f=arr[0];
           for(int i=0;i<m;i++){
            if(i==m-1){
                arr[i]=arr[i]+f;
            }else{
            arr[i]=arr[i]+arr[i+1];
            }
           }
           int ans=0;

            for(int i=0;i<m;i++){
            if(arr[i]%x==0){
                ans+=arr[i];
            }
           }

           return ans;
        }


    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int x=sc.nextInt();


    }
}