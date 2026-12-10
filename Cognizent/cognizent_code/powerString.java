import java.util.*;

public class powerString{

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int power=sc.nextInt();
        String s=sc.next();

        int BulbIndex=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='B'){
                BulbIndex=i;
                break;
            }
        }
        int countHouseLit=0;
        int j=BulbIndex-1;
        int lp=power;
        while(j>=0 && lp>0){
            if(s.charAt(j)=='C'){
                lp++;
                
            }else if(s.charAt(j)=='H'){
                lp--;
                countHouseLit++;
            }
            j--;
        }
        int rp=power;
        int k=BulbIndex+1;
        while(k<s.length() && rp>0){
 if(s.charAt(k)=='C'){
                rp++;
                
            }else if(s.charAt(k)=='H'){
                rp--;
                countHouseLit++;
            }
            k++;
        }
        System.out.println(countHouseLit);
    }
}