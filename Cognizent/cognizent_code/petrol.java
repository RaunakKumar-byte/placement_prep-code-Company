import java.util.*;

public class petrol{

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int i1=sc.nextInt();
        int l=sc.nextInt();
        int[] petrol=new int[l];
        int[] avl=new int[l];
        for(int i=0;i<l;i++){
            petrol[i]=sc.nextInt();

        }

        for(int i=0;i<l;i++){
            avl[i]=sc.nextInt();
            
        }
        int k=0;
        while(k<i1){
            for(int i=0;i<l;i++){
                if(avl[i]==1){
                    petrol[i]=petrol[i]*2;
                }
            }
            k++;
        }
        for(int i=0;i<l;i++){
            System.out.print(petrol[i]+" ");

        }
    }
}