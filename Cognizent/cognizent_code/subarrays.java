import java.util.*;

public class subarrays{

        public static int noofsubarrays(int n,int x,int[] arr){
            int count=0;

           int left=0;
           int right=n-1;
           while(left<right){
            if(arr[left]+arr[right]<=x){
                count+=right-left+1;
                left++;
            }else{
                right--;
            }
           }
            return count;
        }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    }
}