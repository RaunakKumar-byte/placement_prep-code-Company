import java.util.*;

public class ASCII{

   

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        String[] w=new String[n];

        for(int i=0;i<n;i++){
            w[i]=sc.next();
        }
    
    int max=0;
    String ma="";
    int min=Integer.MAX_VALUE;
    String mi="";
    for(int i=0;i<n;i++){
        int sum=0;
        for(int j=0;j<w[i].length();j++){
            sum+=(int)(w[i].charAt(j));
        }
        if(sum>max){
            max=sum;
            ma=w[i];
        }
        if(sum<min){
            min=sum;
            mi=w[i];
        }

    }
    System.out.println(ma+" "+mi);

    }
}