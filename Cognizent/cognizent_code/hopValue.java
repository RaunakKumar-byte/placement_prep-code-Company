import java.util.*;

public class hopValue{

    public static int hope(int[] arr){
        int n=arr.length;
       for(int h=1;h<n;h++){
        boolean valid=true;

            for(int i=0;i<n;i+=h){
                if(arr[i]%2!=0){
                    valid=false;
                    break;
                }
            }
            if(valid){
                return h;
            }
       }
       return -1;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    

    }
}