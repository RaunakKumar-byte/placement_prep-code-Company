import java.util.*;

public class PalindromicStringCount{


        public static int minmpalindromeCount(Strins s,int m){
            int n=s.length();
            long ans=0;

          int l=0;
          int r=n-1;
          while(l<r){
            char a=s.charAt(l);
            char b=s.charAt(r);

            if(a=='?' && b=='?'){
                ans=(ans*26)%m;

            }else if(a=='?' && b=='?' && a!=b){
                return 0;
            }
            left++;
            right++;
          }
           if (left == right && S.charAt(left) == '?') {
        ans = (ans * 26) % M;
    }

    return (int) ans;
        }


    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        String s=sc.next();


    }
}