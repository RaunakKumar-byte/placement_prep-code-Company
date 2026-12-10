import java.util.*;

public class waterTank{

    public static int helper(String s){
        int n=s.length();
        HashSet<String> set=new HashSet<>();
        String res="";
        for(int i=0;i<n;i+=3){
           char[] ch=s.substring(i,i+3).toCharArray();
           Arrays.sort(ch);
           set.add(new String(ch));
        }
       return set.size();
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        String s=sc.next();

        

        
    }
}